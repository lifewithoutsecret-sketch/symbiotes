package com.symbiotes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.symbiotes.SymbiotesMod;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.SymbioteTypes;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Рисует поверх скина слой симбиота, окрашенный в его цвет. */
public class SuitLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(SymbiotesMod.ID, "textures/entity/suit.png");

    public SuitLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick, float age,
                       float headYaw, float headPitch) {
        SymbioteType type = SymbioteTypes.byId(ClientData.SUITS.getOrDefault(player.getId(), ""));
        if (type == null || player.isInvisible()) return;
        pose.pushPose();
        if (type.titan()) {
            pose.scale(1.28F, 1.28F, 1.28F);
            pose.translate(0, -0.18F, 0);
        }
        int color = type.color();
        getParentModel().renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucent(TEXTURE)), light,
                OverlayTexture.NO_OVERLAY,
                ((color >> 16) & 255) / 255F, ((color >> 8) & 255) / 255F, (color & 255) / 255F, 1F);
        if (type.tendrilWalk() && player.isAlive()) {
            renderLegTendrils(pose, buffers, light, player, age);
        }
        pose.popPose();
    }

    /** Четыре живых опорных щупальца с плавным изгибом от шага игрока. */
    private void renderLegTendrils(PoseStack pose, MultiBufferSource buffers, int light,
                                   AbstractClientPlayer player, float age) {
        var vertex = buffers.getBuffer(RenderType.entityTranslucent(TEXTURE));
        float walk = Mth.sin(age * 0.45F) * 0.08F;
        for (int i = 0; i < 4; i++) {
            float side = (i % 2 == 0 ? -1 : 1) * (0.20F + (i / 2) * 0.12F);
            float back = 0.12F + (i / 2) * 0.30F;
            pose.pushPose();
            pose.translate(side, 0.78F, back - 0.22F);
            pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(18F + walk * (i % 2 == 0 ? 1 : -1)));
            pose.scale(0.18F, 0.72F, 0.18F);
            // Reuse the leg mesh as a tapered organic tendril. The suit texture keeps it glossy.
            if (i % 2 == 0) getParentModel().leftLeg.render(pose, vertex, light, OverlayTexture.NO_OVERLAY,
                    0.02F, 0.03F, 0.04F, 0.95F);
            else getParentModel().rightLeg.render(pose, vertex, light, OverlayTexture.NO_OVERLAY,
                    0.02F, 0.03F, 0.04F, 0.95F);
            pose.popPose();
        }
    }
}
