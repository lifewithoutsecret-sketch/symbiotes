package com.symbiotes.common;

import com.symbiotes.core.SymbioteType;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public class FlaskItem extends Item {
    public final SymbioteType type;
    public final boolean creative;

    public FlaskItem(SymbioteType type, boolean creative) {
        super(new Properties().stacksTo(1).rarity(creative ? Rarity.EPIC : Rarity.RARE).fireResistant());
        this.type = type;
        this.creative = creative;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player instanceof ServerPlayer serverPlayer) {
            SymbioteData data = SymbioteData.of(player);
            if (data.type() != null) {
                player.displayClientMessage(Component.translatable("message.symbiotes.already"), true);
                return InteractionResultHolder.fail(stack);
            }
            boolean consume = !player.getAbilities().instabuild;
            data.bind(type, creative, consume);
            if (consume) stack.shrink(1);
            level.playSound(null, player.blockPosition(), SoundEvents.SLIME_SQUISH, SoundSource.PLAYERS, 1F, 0.5F);
            player.displayClientMessage(Component.translatable("message.symbiotes.bound"), false);
            Voice.say(serverPlayer, "bound");
            Network.sync(serverPlayer);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return creative;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        String key = creative ? "tooltip.symbiotes.creative" : "tooltip.symbiotes.survival";
        lines.add(Component.translatable(key).withStyle(ChatFormatting.GRAY));
    }
}
