package com.symbiotes.common;

import com.symbiotes.client.ClientData;
import com.symbiotes.core.SymbioteType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.ArrayDeque;
import java.util.HashSet;

/** Превращение руки в топор или клинок. Работает, только когда в главной руке пусто. */
public final class Morph {
    /** Что сейчас в руке: "", "axe" или "blade". Работает и на клиенте, и на сервере. */
    public static String active(Player player) {
        if (!player.getMainHandItem().isEmpty()) return "";
        SymbioteData data = player.level().isClientSide
                ? new SymbioteData(ClientData.data) : SymbioteData.of(player);
        return data.suit() && data.hunger() > 0 ? data.morph() : "";
    }

    /** Рука → топор → клинок (со 2 уровня) → рука. */
    public static void cycle(ServerPlayer player) {
        SymbioteData data = SymbioteData.of(player);
        if (!data.suit()) return;
        int level = data.level("weapon");
        if (!Abilities.unlocked(player, level)) return;
        String next = switch (data.morph()) {
            case "" -> "axe";
            case "axe" -> level >= 2 ? "blade" : "";
            default -> "";
        };
        data.setMorph(next);
        player.serverLevel().sendParticles(ParticleTypes.SQUID_INK,
                player.getX(), player.getY() + 1, player.getZ(), 30, 0.4, 0.3, 0.4, 0.05);
        Abilities.sound(player, SoundEvents.SLIME_BLOCK_BREAK, 0.5F);
        Abilities.updateFists(player);
        Network.sync(player);
    }

    /** Топор валит дерево целиком (до 64 брёвен). С Shift — по одному. */
    public static void fell(ServerPlayer player, Level level, BlockPos start) {
        var queue = new ArrayDeque<BlockPos>();
        var seen = new HashSet<BlockPos>();
        queue.add(start);
        seen.add(start);
        int broken = 0;
        while (!queue.isEmpty() && broken < 64) {
            BlockPos pos = queue.poll();
            if (!pos.equals(start)) {
                if (!level.destroyBlock(pos, true, player)) continue;
                broken++;
            }
            for (BlockPos near : BlockPos.betweenClosed(pos.offset(-1, 0, -1), pos.offset(1, 1, 1))) {
                if (level.getBlockState(near).is(BlockTags.LOGS) && seen.add(near.immutable())) {
                    queue.add(near.immutable());
                }
            }
        }
    }

    public static boolean is(SymbioteType type) {
        return type != null && type.skill("weapon") != null;
    }

    private Morph() {
    }
}
