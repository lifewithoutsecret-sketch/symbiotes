package com.symbiotes.common;

import com.symbiotes.core.SymbioteType;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Реплики симбиота в чате. По три варианта на каждую тему: voice.symbiotes.<тема>.0..2 */
public final class Voice {
    public static void say(ServerPlayer player, String topic) {
        SymbioteType type = SymbioteData.of(player).type();
        if (type == null) return;
        Component name = Component.translatable("symbiote.symbiotes." + type.id())
                .withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.BOLD);
        Component line = Component.translatable("voice.symbiotes." + topic + "." + player.getRandom().nextInt(3))
                .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC);
        player.sendSystemMessage(Component.empty().append(name).append(": ").append(line));
        player.playNotifySound(SoundEvents.WARDEN_AMBIENT, SoundSource.PLAYERS, 0.4F, 1.4F);
    }

    private Voice() {
    }
}
