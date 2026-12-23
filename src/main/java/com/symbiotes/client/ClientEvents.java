package com.symbiotes.client;

import com.symbiotes.SymbiotesMod;
import com.symbiotes.common.Network;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.SymbioteTypes;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraftforge.client.event.RenderArmEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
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
        while (ClientSetup.SLAM.consumeClick()) Network.send(Network.Action.SLAM);
        while (ClientSetup.SPIKES.consumeClick()) Network.send(Network.Action.SPIKES);
        while (ClientSetup.CHARGE.consumeClick()) Network.send(Network.Action.CHARGE);
        while (ClientSetup.SHIELD.consumeClick()) Network.send(Network.Action.SHIELD);
        while (ClientSetup.DEVOUR.consumeClick()) Network.send(Network.Action.DEVOUR);
        while (ClientSetup.MORPH.consumeClick()) Network.send(Network.Action.MORPH);
    }

    /** Громила крупнее целиком: и скин, и броня, поэтому ничего не разъезжается. */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void before(RenderPlayerEvent.Pre event) {
        event.getPoseStack().pushPose();
        SymbioteType type = suit(event.getEntity().getId());
        if (type != null && type.titan()) event.getPoseStack().scale(1.22F, 1.22F, 1.22F);
    }

    @SubscribeEvent
    public static void after(RenderPlayerEvent.Post event) {
        event.getPoseStack().popPose();
    }

    @SubscribeEvent
    public static void arm(RenderArmEvent event) {
        SymbioteType type = suit(event.getPlayer().getId());
        if (type == null || event.getPlayer().isInvisible()) return;
        SuitModels.renderArm(type, ClientData.MORPHS.getOrDefault(event.getPlayer().getId(), ""),
                event.getArm() == HumanoidArm.RIGHT, event.getPoseStack(),
                event.getMultiBufferSource(), event.getPackedLight());
    }

    private static SymbioteType suit(int entityId) {
        return SymbioteTypes.byId(ClientData.SUITS.getOrDefault(entityId, ""));
    }

    @SubscribeEvent
    public static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientData.clear();
    }

    private ClientEvents() {
    }
}
