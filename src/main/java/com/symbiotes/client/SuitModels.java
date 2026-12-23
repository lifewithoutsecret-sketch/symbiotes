package com.symbiotes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.symbiotes.SymbiotesMod;
import com.symbiotes.core.SymbioteType;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

/** Объёмные детали костюма: тяжёлая модель для Громилы, лёгкая для остальных. */
public final class SuitModels {
    public static final ModelLayerLocation HEAVY = layer("heavy");
    public static final ModelLayerLocation HEAVY_GLOW = layer("heavy_glow");
    public static final ModelLayerLocation LIGHT = layer("light");
    public static final ModelLayerLocation LIGHT_GLOW = layer("light_glow");
    public static final ModelLayerLocation AXE = layer("axe");
    public static final ModelLayerLocation BLADE = layer("blade");
    private static final String[] PARTS = {"head", "body", "right_arm", "left_arm", "right_leg", "left_leg"};

    private static ModelPart heavy;
    private static ModelPart heavyGlow;
    private static ModelPart light;
    private static ModelPart lightGlow;
    private static ModelPart axe;
    private static ModelPart blade;

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(new ResourceLocation(SymbiotesMod.ID, "suit"), name);
    }

    public static void bake(EntityModelSet models) {
        heavy = models.bakeLayer(HEAVY);
        heavyGlow = models.bakeLayer(HEAVY_GLOW);
        light = models.bakeLayer(LIGHT);
        lightGlow = models.bakeLayer(LIGHT_GLOW);
        axe = models.bakeLayer(AXE);
        blade = models.bakeLayer(BLADE);
    }

    public static ResourceLocation texture(SymbioteType type, String suffix) {
        return new ResourceLocation(SymbiotesMod.ID, "textures/entity/" + type.id() + suffix + ".png");
    }

    /** Все детали, повторяя позу игрока. */
    public static void render(SymbioteType type, HumanoidModel<?> pose, PoseStack stack, MultiBufferSource buffers,
                              int packedLight) {
        ModelPart[] source = {pose.head, pose.body, pose.rightArm, pose.leftArm, pose.rightLeg, pose.leftLeg};
        for (int i = 0; i < PARTS.length; i++) {
            ModelPart solid = (type.titan() ? heavy : light).getChild(PARTS[i]);
            ModelPart glow = (type.titan() ? heavyGlow : lightGlow).getChild(PARTS[i]);
            solid.copyFrom(source[i]);
            glow.copyFrom(source[i]);
            draw(type, solid, stack, buffers.getBuffer(RenderType.entityCutoutNoCull(texture(type, ""))), packedLight);
            // Глаза светятся в темноте.
            draw(type, glow, stack, buffers.getBuffer(RenderType.eyes(texture(type, ""))), 15728640);
        }
    }

    /** Топор или клинок на правой руке. */
    public static void renderWeapon(SymbioteType type, String morph, ModelPart arm, PoseStack stack,
                                    MultiBufferSource buffers, int packedLight) {
        ModelPart weapon = morph.equals("axe") ? axe : morph.equals("blade") ? blade : null;
        if (weapon == null) return;
        ModelPart part = weapon.getChild("right_arm");
        part.copyFrom(arm);
        draw(type, part, stack, buffers.getBuffer(RenderType.entityCutoutNoCull(texture(type, "_" + morph))),
                packedLight);
    }

    /** Рука от первого лица. */
    public static void renderArm(SymbioteType type, String morph, boolean right, PoseStack stack, MultiBufferSource buffers,
                                 int packedLight) {
        ModelPart arm = (type.titan() ? heavy : light).getChild(right ? "right_arm" : "left_arm");
        arm.setPos(right ? -5F : 5F, 2F, 0F);
        arm.setRotation(0F, 0F, right ? 0.1F : -0.1F);
        draw(type, arm, stack, buffers.getBuffer(RenderType.entityCutoutNoCull(texture(type, ""))), packedLight);
        if (right) renderWeapon(type, morph, arm, stack, buffers, packedLight);
    }

    private static void draw(SymbioteType type, ModelPart part, PoseStack stack, VertexConsumer consumer, int light) {
        part.render(stack, consumer, light, OverlayTexture.NO_OVERLAY, 1F, 1F, 1F, 1F);
    }

    private SuitModels() {
    }
}
