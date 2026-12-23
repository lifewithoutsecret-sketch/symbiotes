package com.symbiotes.common;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.npc.AbstractVillager;

/** Голод симбиота. */
public final class Feeding {
    private static final int SECONDS_PER_POINT = 12; // от сытого до голодного — 20 минут
    private static final int ANIMAL = 12;
    private static final int VILLAGER = 60;

    public static boolean starving(ServerPlayer player) {
        return SymbioteData.of(player).hunger() == 0;
    }

    /** Вызывается раз в секунду, пока костюм надет. */
    public static void everySecond(ServerPlayer player) {
        if (player.isCreative() || player.isSpectator()) return;
        SymbioteData data = SymbioteData.of(player);
        long second = player.level().getGameTime() / 20;
        if (data.hunger() == 0) {
            player.causeFoodExhaustion(0.2F);
            if (second % 60 == 0) Voice.say(player, "starving");
            return;
        }
        if (second % SECONDS_PER_POINT != 0) return;
        int left = data.hunger() - 1;
        data.setHunger(left);
        if (left == 50) Voice.say(player, "peckish");
        if (left == 25) Voice.say(player, "hungry");
        if (left == 0) {
            Voice.say(player, "starving");
            Abilities.refresh(player);
        }
        Network.sync(player);
    }

    public static void onKill(ServerPlayer player, LivingEntity victim) {
        SymbioteData data = SymbioteData.of(player);
        if (data.type() == null) return;
        int food = victim instanceof AbstractVillager ? VILLAGER : victim instanceof Animal ? ANIMAL : 0;
        if (food == 0) return;
        int before = data.hunger();
        data.setHunger(before + food);
        if (food == VILLAGER) Voice.say(player, "villager");
        else if (before <= 50) Voice.say(player, "fed");
        Network.sync(player);
    }

    private Feeding() {
    }
}
