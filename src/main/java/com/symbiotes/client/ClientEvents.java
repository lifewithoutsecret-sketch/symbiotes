package com.symbiotes.client;

import com.symbiotes.SymbiotesMod;
import com.symbiotes.common.Network;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SymbiotesMod.ID, value = Dist.CLIENT)
public final class ClientEvents {
    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END || mc.player == null) return;
        while (ClientSetup.MENU.consumeClick()) {
            if (ClientData.data.getString("Active").isEmpty()) {
                mc.player.displayClientMessage(Component.translatable("message.symbiotes.none"), true);
            } else {
                mc.setScreen(new SymbioteScreen());
            }
        }
        while (ClientSetup.SUIT.consumeClick()) Network.send(Network.Action.TOGGLE_SUIT);
        while (ClientSetup.TENDRIL.consumeClick()) Network.send(Network.Action.TENDRIL);
        while (ClientSetup.ROAR.consumeClick()) Network.send(Network.Action.ROAR);
    }

    @SubscribeEvent
    public static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientData.clear();
    }

    private ClientEvents() {
    }
}
