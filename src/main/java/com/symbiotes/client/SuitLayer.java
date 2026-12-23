package com.symbiotes.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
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
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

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
        int color = type.color();
        float red = ((color >> 16) & 255) / 255F;
        float green = ((color >> 8) & 255) / 255F;
        float blue = (color & 255) / 255F;

        pose.pushPose();
        if (type.titan()) {
            // Увеличиваем и поднимаем так, чтобы ступни (y = 1.5) остались на земле.
            float scale = 1.28F;
            pose.scale(scale, scale, scale);
            pose.translate(0, 1.5F / scale - 1.5F, 0);
        }
        getParentModel().renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucent(TEXTURE)), light,
                OverlayTexture.NO_OVERLAY, red, green, blue, 1F);
        pose.popPose();

        if (type.tendrilWalk() && player.isAlive() && !player.isPassenger() && !player.isSwimming()
                && !player.isFallFlying()) {
            VertexConsumer vertex = buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
            for (int i = 0; i < 4; i++) {
                renderTendril(pose, vertex, light, i, limbSwing, limbSwingAmount, age, red, green, blue);
            }
        }
    }

    /** Одно изогнутое щупальце: от спины дугой вверх и вниз до земли. Ось Y модели смотрит вниз. */
    private void renderTendril(PoseStack pose, VertexConsumer vertex, int light, int index,
                               float limbSwing, float limbSwingAmount, float age,
                               float red, float green, float blue) {
        float side = index % 2 == 0 ? -1F : 1F;
        boolean rear = index >= 2;
        float phase = index * 1.7F;
        float step = limbSwing * 0.66F + (index == 0 || index == 3 ? 0F : Mth.PI);
        float amount = Math.min(limbSwingAmount, 1F);
        float wave = Mth.sin(age * 0.12F + phase) * 0.08F;

        Vec3 start = new Vec3(side * 0.12F, rear ? 0.55F : 0.22F, 0.14F);
        Vec3 bend = new Vec3(side * (rear ? 0.85F : 1.1F) + wave, rear ? -0.05F : -0.55F, rear ? 0.9F : 0.35F);
        Vec3 foot = new Vec3(side * (rear ? 0.7F : 0.95F),
                1.5F - Math.max(0F, Mth.sin(step)) * 0.35F * amount,
                (rear ? 0.85F : -0.45F) + Mth.cos(step) * 0.4F * amount);

        int segments = 18;
        int sides = 6;
        Vec3[] previous = null;
        Vec3[] previousNormals = null;
        Matrix4f matrix = pose.last().pose();
        Matrix3f normal = pose.last().normal();
        for (int s = 0; s <= segments; s++) {
            float t = s / (float) segments;
            float u = 1F - t;
            Vec3 point = start.scale(u * u).add(bend.scale(2F * u * t)).add(foot.scale(t * t))
                    .add(0, 0, Mth.sin(t * 9F - age * 0.25F + phase) * 0.05F * Mth.sin(t * Mth.PI));
            Vec3 along = bend.subtract(start).scale(u).add(foot.subtract(bend).scale(t)).normalize();
            Vec3 across = along.cross(new Vec3(0, 0, 1)).normalize();
            Vec3 other = along.cross(across).normalize();
            float radius = Mth.lerp(t, 0.11F, 0.025F) * (1F + 0.18F * Mth.sin(t * 22F - age * 0.3F));

            Vec3[] ring = new Vec3[sides];
            Vec3[] normals = new Vec3[sides];
            for (int k = 0; k < sides; k++) {
                float angle = Mth.TWO_PI * k / sides;
                normals[k] = across.scale(Mth.cos(angle)).add(other.scale(Mth.sin(angle)));
                ring[k] = point.add(normals[k].scale(radius));
            }
            if (previous != null) {
                float v0 = (s - 1) / (float) segments;
                for (int k = 0; k < sides; k++) {
                    int next = (k + 1) % sides;
                    float u0 = k / (float) sides;
                    float u1 = (k + 1) / (float) sides;
                    put(vertex, matrix, normal, previous[k], previousNormals[k], u0, v0, light, red, green, blue);
                    put(vertex, matrix, normal, previous[next], previousNormals[next], u1, v0, light, red, green, blue);
                    put(vertex, matrix, normal, ring[next], normals[next], u1, t, light, red, green, blue);
                    put(vertex, matrix, normal, ring[k], normals[k], u0, t, light, red, green, blue);
                }
            }
            previous = ring;
            previousNormals = normals;
        }
    }

    private static void put(VertexConsumer vertex, Matrix4f matrix, Matrix3f normal, Vec3 p, Vec3 n,
                            float u, float v, int light, float red, float green, float blue) {
        vertex.vertex(matrix, (float) p.x, (float) p.y, (float) p.z)
                .color(red, green, blue, 1F)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normal, (float) n.x, (float) n.y, (float) n.z)
                .endVertex();
    }
}
