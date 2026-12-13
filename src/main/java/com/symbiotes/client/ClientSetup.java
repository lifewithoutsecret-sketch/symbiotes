package com.symbiotes.client;

import com.symbiotes.SymbiotesMod;
import com.symbiotes.common.FlaskItem;
import com.symbiotes.common.ModItems;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.model.EntityModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = SymbiotesMod.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    private static final String CATEGORY = "key.categories.symbiotes";
    static final KeyMapping MENU = new KeyMapping("key.symbiotes.menu", GLFW.GLFW_KEY_G, CATEGORY);
    static final KeyMapping SUIT = new KeyMapping("key.symbiotes.suit", GLFW.GLFW_KEY_V, CATEGORY);
    static final KeyMapping TENDRIL = new KeyMapping("key.symbiotes.tendril", GLFW.GLFW_KEY_R, CATEGORY);
    static final KeyMapping ROAR = new KeyMapping("key.symbiotes.roar", GLFW.GLFW_KEY_Z, CATEGORY);

    @SubscribeEvent
    public static void keys(RegisterKeyMappingsEvent event) {
        event.register(MENU);
        event.register(SUIT);
        event.register(TENDRIL);
        event.register(ROAR);
    }

    @SubscribeEvent
    public static void colors(RegisterColorHandlersEvent.Item event) {
        ModItems.FLASKS.forEach(flask -> event.register(
                (stack, layer) -> layer == 0 ? ((FlaskItem) stack.getItem()).type.color() : 0xFFFFFF,
                flask.get()));
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            LivingEntityRenderer<? extends Player, ? extends EntityModel<? extends Player>> renderer =
                    event.getSkin(skin);
            if (renderer instanceof PlayerRenderer player) {
                player.addLayer(new SuitLayer(player));
            }
        }
    }

    private ClientSetup() {
    }
}
