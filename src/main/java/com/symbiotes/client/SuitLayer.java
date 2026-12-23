package com.symbiotes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.SymbioteTypes;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

/** Закрашивает скин цветом симбиота и надевает поверх объёмные детали. */
public class SuitLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public SuitLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick, float age,
                       float headYaw, float headPitch) {
        SymbioteType type = SymbioteTypes.byId(ClientData.SUITS.getOrDefault(player.getId(), ""));
        if (type == null || player.isInvisible()) return;
        getParentModel().renderToBuffer(pose,
                buffers.getBuffer(RenderType.entityCutoutNoCull(SuitModels.texture(type, "_skin"))), light,
                OverlayTexture.NO_OVERLAY, 1F, 1F, 1F, 1F);
        SuitModels.render(type, getParentModel(), pose, buffers, light);
        if (player.getMainHandItem().isEmpty()) {
            SuitModels.renderWeapon(type, ClientData.MORPHS.getOrDefault(player.getId(), ""),
                    getParentModel().rightArm, pose, buffers, light);
        }
    }
}
