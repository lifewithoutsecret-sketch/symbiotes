package com.symbiotes.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Сгенерировано tools/gen_model.py, руками не править. */
public final class SuitGeometry {
    public static LayerDefinition heavy() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        add(head, "c0", 0, 0, 10, 10, 10, -0.2F, -0.2F, -0.2F, 0.0F, -4.1F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(head, "c1", 48, 42, 5, 1, 1, -0.2F, 0.1F, 0.05F, -2.4F, -6.9F, -4.9F, 0.0F, 0.0F, 0.4189F);
        add(head, "c2", 180, 20, 2, 4, 4, -0.2F, -0.2F, -0.2F, -4.5F, -1.6F, -3.4F, 0.0F, 0.0F, -0.2094F);
        add(head, "c3", 66, 42, 5, 1, 1, -0.2F, 0.1F, 0.05F, 2.4F, -6.9F, -4.9F, 0.0F, 0.0F, -0.4189F);
        add(head, "c4", 192, 20, 2, 4, 4, -0.2F, -0.2F, -0.2F, 4.5F, -1.6F, -3.4F, 0.0F, 0.0F, 0.2094F);
        add(head, "c5", 84, 37, 8, 3, 1, -0.1F, -0.05F, -0.3F, 0.0F, -1.25F, -4.82F, 0.0F, 0.0F, 0.0F);
        add(head, "c6", 78, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, -3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c7", 162, 37, 1, 2, 1, -0.125F, -0.15F, -0.275F, -1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c8", 82, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, -0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c9", 86, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, 0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c10", 166, 37, 1, 2, 1, -0.125F, -0.15F, -0.275F, 1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c11", 90, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, 3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c12", 94, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, -2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c13", 98, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, -1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c14", 102, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, 0.0F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c15", 106, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, 1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c16", 110, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, 2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c17", 170, 37, 9, 1, 2, -0.2F, 0.15F, 0.0F, 0.0F, 0.65F, -4.3F, 0.0F, 0.0F, 0.0F);
        add(head, "c18", 192, 37, 2, 2, 1, 0.0F, 0.2F, -0.2F, 0.45F, 0.2F, -5.55F, -0.1396F, 0.0F, 0.0F);
        add(head, "c19", 198, 37, 2, 2, 1, -0.25F, 0.1F, -0.25F, 0.8F, 2.1F, -5.9F, -0.2443F, 0.0F, -0.2094F);
        add(head, "c20", 218, 0, 2, 1, 8, 0.1F, 0.2F, 0.1F, 0.0F, -9.3F, -0.6F, 0.0F, 0.0F, 0.0F);
        add(head, "c21", 204, 20, 2, 1, 7, -0.2F, 0.2F, -0.2F, -3.4F, -9.1F, 0.4F, 0.0F, 0.0F, -0.3142F);
        add(head, "c22", 222, 20, 2, 1, 7, -0.2F, 0.2F, -0.2F, 3.4F, -9.1F, 0.4F, 0.0F, 0.0F, 0.3142F);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        add(body, "c0", 40, 0, 11, 6, 6, 0.2F, 0.1F, 0.2F, 0.0F, 2.7F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(body, "c1", 0, 20, 9, 4, 5, 0.1F, -0.1F, 0.2F, 0.0F, 7.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(body, "c2", 0, 37, 6, 4, 1, -0.25F, 0.1F, -0.05F, -2.85F, 2.3F, -3.25F, 0.0F, 0.0F, 0.1222F);
        add(body, "c3", 176, 29, 5, 2, 5, -0.2F, 0.2F, 0.2F, -4.3F, -0.1F, 0.5F, 0.0F, 0.0F, -0.384F);
        add(body, "c4", 28, 20, 1, 4, 5, 0.1F, 0.1F, -0.1F, -4.7F, 7.4F, -0.2F, 0.0F, 0.0F, -0.2094F);
        add(body, "c5", 114, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, -1.55F, 6.3F, -2.85F, 0.0F, 0.0F, 0.1047F);
        add(body, "c6", 122, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, -1.55F, 8.0F, -2.85F, 0.0F, 0.0F, 0.1047F);
        add(body, "c7", 130, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, -1.55F, 9.7F, -2.85F, 0.0F, 0.0F, 0.1047F);
        add(body, "c8", 14, 37, 6, 4, 1, -0.25F, 0.1F, -0.05F, 2.85F, 2.3F, -3.25F, 0.0F, 0.0F, -0.1222F);
        add(body, "c9", 196, 29, 5, 2, 5, -0.2F, 0.2F, 0.2F, 4.3F, -0.1F, 0.5F, 0.0F, 0.0F, 0.384F);
        add(body, "c10", 40, 20, 1, 4, 5, 0.1F, 0.1F, -0.1F, 4.7F, 7.4F, -0.2F, 0.0F, 0.0F, 0.2094F);
        add(body, "c11", 138, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, 1.55F, 6.3F, -2.85F, 0.0F, 0.0F, -0.1047F);
        add(body, "c12", 146, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, 1.55F, 8.0F, -2.85F, 0.0F, 0.0F, -0.1047F);
        add(body, "c13", 154, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, 1.55F, 9.7F, -2.85F, 0.0F, 0.0F, -0.1047F);
        add(body, "c14", 216, 29, 9, 2, 5, 0.0F, 0.0F, 0.1F, 0.0F, 11.1F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(body, "c15", 0, 29, 8, 6, 2, 0.2F, -0.2F, -0.2F, 0.0F, 3.0F, 3.6F, 0.0F, 0.0F, 0.0F);
        add(body, "c16", 28, 37, 1, 1, 4, 0.1F, 0.1F, -0.2F, 0.0F, 0.6F, 5.0F, 0.4887F, 0.0F, 0.0F);
        add(body, "c17", 38, 37, 1, 1, 4, 0.1F, 0.1F, 0.1F, 0.0F, 3.2F, 5.3F, 0.4887F, 0.0F, 0.0F);
        add(body, "c18", 102, 37, 1, 1, 3, 0.1F, 0.1F, 0.1F, 0.0F, 6.0F, 4.4F, 0.4887F, 0.0F, 0.0F);
        add(body, "c19", 204, 37, 1, 1, 2, 0.1F, 0.1F, 0.2F, 0.0F, 8.6F, 3.6F, 0.4887F, 0.0F, 0.0F);
        add(body, "c20", 162, 42, 5, 1, 1, -0.1F, -0.1F, -0.35F, -2.3F, 1.5F, -4.1F, 0.0F, 0.0F, 0.4887F);
        add(body, "c21", 174, 42, 4, 1, 1, -0.2F, -0.175F, -0.35F, -3.0F, 3.3F, -4.1F, 0.0F, 0.0F, 0.2094F);
        add(body, "c22", 184, 42, 3, 1, 1, 0.0F, -0.225F, -0.35F, -2.5F, 4.9F, -4.1F, 0.0F, 0.0F, -0.3491F);
        add(body, "c23", 48, 37, 1, 4, 1, -0.1F, 0.2F, -0.35F, -0.65F, 3.6F, -4.1F, 0.0F, 0.0F, -0.2443F);
        add(body, "c24", 192, 42, 5, 1, 1, -0.1F, -0.1F, -0.35F, 2.3F, 1.5F, -4.1F, 0.0F, 0.0F, -0.4887F);
        add(body, "c25", 204, 42, 4, 1, 1, -0.2F, -0.175F, -0.35F, 3.0F, 3.3F, -4.1F, 0.0F, 0.0F, -0.2094F);
        add(body, "c26", 214, 42, 3, 1, 1, 0.0F, -0.225F, -0.35F, 2.5F, 4.9F, -4.1F, 0.0F, 0.0F, 0.3491F);
        add(body, "c27", 52, 37, 1, 4, 1, -0.1F, 0.2F, -0.35F, 0.65F, 3.6F, -4.1F, 0.0F, 0.0F, 0.2443F);
        add(body, "c28", 210, 37, 2, 2, 1, -0.15F, -0.05F, -0.35F, 0.0F, 2.6F, -4.15F, 0.0F, 0.0F, 0.0F);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        add(right_arm, "c0", 74, 0, 7, 4, 7, -0.2F, 0.2F, -0.2F, -1.7F, -0.7F, 0.0F, 0.0F, 0.0F, -0.1047F);
        add(right_arm, "c1", 20, 29, 7, 1, 7, 0.0F, 0.05F, 0.0F, -1.8F, 1.5F, 0.0F, 0.0F, 0.0F, -0.1047F);
        add(right_arm, "c2", 110, 37, 1, 3, 1, 0.15F, -0.1F, 0.15F, -2.6F, -3.5F, -1.4F, 0.0F, 0.0F, -0.4189F);
        add(right_arm, "c3", 216, 37, 1, 2, 1, 0.1F, 0.2F, 0.1F, -3.8F, -2.8F, 1.3F, 0.0F, 0.0F, -0.6981F);
        add(right_arm, "c4", 52, 20, 5, 4, 5, 0.1F, 0.1F, 0.1F, -1.3F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c5", 130, 0, 6, 5, 6, 0.1F, 0.1F, 0.1F, -1.4F, 7.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c6", 76, 29, 7, 1, 7, -0.15F, 0.0F, -0.15F, -1.4F, 5.1F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c7", 92, 20, 6, 3, 6, -0.1F, -0.1F, -0.1F, -1.4F, 10.6F, -0.2F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c8", 56, 37, 1, 3, 2, 0.0F, 0.1F, -0.2F, -4.7F, 7.0F, 0.6F, 0.0F, 0.0F, 0.4189F);
        add(right_arm, "c9", 224, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, -3.0F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        add(right_arm, "c10", 232, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, -1.4F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        add(right_arm, "c11", 240, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, 0.2F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        add(left_arm, "c0", 102, 0, 7, 4, 7, -0.2F, 0.2F, -0.2F, 1.7F, -0.7F, 0.0F, 0.0F, 0.0F, 0.1047F);
        add(left_arm, "c1", 48, 29, 7, 1, 7, 0.0F, 0.05F, 0.0F, 1.8F, 1.5F, 0.0F, 0.0F, 0.0F, 0.1047F);
        add(left_arm, "c2", 114, 37, 1, 3, 1, 0.15F, -0.1F, 0.15F, 2.6F, -3.5F, -1.4F, 0.0F, 0.0F, 0.4189F);
        add(left_arm, "c3", 220, 37, 1, 2, 1, 0.1F, 0.2F, 0.1F, 3.8F, -2.8F, 1.3F, 0.0F, 0.0F, 0.6981F);
        add(left_arm, "c4", 72, 20, 5, 4, 5, 0.1F, 0.1F, 0.1F, 1.3F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(left_arm, "c5", 154, 0, 6, 5, 6, 0.1F, 0.1F, 0.1F, 1.4F, 7.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(left_arm, "c6", 104, 29, 7, 1, 7, -0.15F, 0.0F, -0.15F, 1.4F, 5.1F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(left_arm, "c7", 116, 20, 6, 3, 6, -0.1F, -0.1F, -0.1F, 1.4F, 10.6F, -0.2F, 0.0F, 0.0F, 0.0F);
        add(left_arm, "c8", 62, 37, 1, 3, 2, 0.0F, 0.1F, -0.2F, 4.7F, 7.0F, 0.6F, 0.0F, 0.0F, -0.4189F);
        add(left_arm, "c9", 228, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, 3.0F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        add(left_arm, "c10", 236, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, 1.4F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        add(left_arm, "c11", 244, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, -0.2F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        add(right_leg, "c0", 178, 0, 5, 5, 5, -0.05F, 0.2F, 0.1F, -0.35F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_leg, "c1", 68, 37, 3, 4, 1, 0.2F, 0.0F, -0.1F, -0.6F, 2.4F, -2.7F, 0.0F, 0.0F, 0.1396F);
        add(right_leg, "c2", 118, 37, 4, 2, 2, -0.1F, 0.2F, -0.2F, -0.2F, 5.8F, -2.8F, 0.0F, 0.0F, 0.0F);
        add(right_leg, "c3", 248, 37, 1, 1, 2, 0.0F, 0.0F, -0.1F, -0.2F, 5.2F, -4.0F, 0.5236F, 0.0F, 0.0F);
        add(right_leg, "c4", 140, 20, 5, 4, 5, -0.1F, 0.0F, 0.0F, -0.35F, 8.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_leg, "c5", 132, 29, 5, 2, 6, 0.0F, 0.2F, 0.2F, -0.4F, 10.9F, -0.7F, 0.0F, 0.0F, 0.0F);
        add(right_leg, "c6", 6, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, -1.8F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        add(right_leg, "c7", 18, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, -0.3F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        add(right_leg, "c8", 30, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, 1.2F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        add(left_leg, "c0", 198, 0, 5, 5, 5, -0.05F, 0.2F, 0.1F, 0.35F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(left_leg, "c1", 76, 37, 3, 4, 1, 0.2F, 0.0F, -0.1F, 0.6F, 2.4F, -2.7F, 0.0F, 0.0F, -0.1396F);
        add(left_leg, "c2", 130, 37, 4, 2, 2, -0.1F, 0.2F, -0.2F, 0.2F, 5.8F, -2.8F, 0.0F, 0.0F, 0.0F);
        add(left_leg, "c3", 0, 42, 1, 1, 2, 0.0F, 0.0F, -0.1F, 0.2F, 5.2F, -4.0F, 0.5236F, 0.0F, 0.0F);
        add(left_leg, "c4", 160, 20, 5, 4, 5, -0.1F, 0.0F, 0.0F, 0.35F, 8.4F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(left_leg, "c5", 154, 29, 5, 2, 6, 0.0F, 0.2F, 0.2F, 0.4F, 10.9F, -0.7F, 0.0F, 0.0F, 0.0F);
        add(left_leg, "c6", 12, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, 1.8F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        add(left_leg, "c7", 24, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, 0.3F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        add(left_leg, "c8", 36, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, -1.2F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition heavyGlow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        add(head, "c0", 142, 37, 4, 2, 1, -0.2F, -0.15F, -0.3F, -2.3F, -5.1F, -4.95F, 0.0F, 0.0F, 0.4189F);
        add(head, "c1", 42, 42, 2, 1, 1, 0.0F, 0.15F, -0.3F, -3.35F, -6.0F, -4.97F, 0.0F, 0.0F, 0.6632F);
        add(head, "c2", 152, 37, 4, 2, 1, -0.2F, -0.15F, -0.3F, 2.3F, -5.1F, -4.95F, 0.0F, 0.0F, -0.4189F);
        add(head, "c3", 60, 42, 2, 1, 1, 0.0F, 0.15F, -0.3F, 3.35F, -6.0F, -4.97F, 0.0F, 0.0F, -0.6632F);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition light() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        add(head, "c0", 0, 0, 10, 10, 10, -0.2F, -0.2F, -0.2F, 0.0F, -4.1F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(head, "c1", 88, 20, 5, 1, 1, -0.2F, 0.1F, 0.05F, -2.4F, -6.9F, -4.9F, 0.0F, 0.0F, 0.4189F);
        add(head, "c2", 148, 0, 2, 4, 4, -0.2F, -0.2F, -0.2F, -4.5F, -1.6F, -3.4F, 0.0F, 0.0F, -0.2094F);
        add(head, "c3", 106, 20, 5, 1, 1, -0.2F, 0.1F, 0.05F, 2.4F, -6.9F, -4.9F, 0.0F, 0.0F, -0.4189F);
        add(head, "c4", 160, 0, 2, 4, 4, -0.2F, -0.2F, -0.2F, 4.5F, -1.6F, -3.4F, 0.0F, 0.0F, 0.2094F);
        add(head, "c5", 220, 0, 8, 3, 1, -0.1F, -0.05F, -0.3F, 0.0F, -1.25F, -4.82F, 0.0F, 0.0F, 0.0F);
        add(head, "c6", 118, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, -3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c7", 10, 20, 1, 2, 1, -0.125F, -0.15F, -0.275F, -1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c8", 122, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, -0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c9", 126, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, 0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c10", 14, 20, 1, 2, 1, -0.125F, -0.15F, -0.275F, 1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c11", 130, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, 3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c12", 134, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, -2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c13", 138, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, -1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c14", 142, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, 0.0F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c15", 146, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, 1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c16", 150, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, 2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
        add(head, "c17", 18, 20, 9, 1, 2, -0.2F, 0.15F, 0.0F, 0.0F, 0.65F, -4.3F, 0.0F, 0.0F, 0.0F);
        add(head, "c18", 40, 20, 2, 2, 1, 0.0F, 0.2F, -0.2F, 0.45F, 0.2F, -5.55F, -0.1396F, 0.0F, 0.0F);
        add(head, "c19", 46, 20, 2, 2, 1, -0.25F, 0.1F, -0.25F, 0.8F, 2.1F, -5.9F, -0.2443F, 0.0F, -0.2094F);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        add(body, "c0", 40, 0, 9, 12, 5, -0.2F, 0.1F, -0.1F, 0.0F, 5.9F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(body, "c1", 154, 20, 5, 1, 1, -0.1F, -0.1F, -0.35F, -2.3F, 1.5F, -2.75F, 0.0F, 0.0F, 0.4887F);
        add(body, "c2", 166, 20, 4, 1, 1, -0.2F, -0.175F, -0.35F, -3.0F, 3.3F, -2.75F, 0.0F, 0.0F, 0.2094F);
        add(body, "c3", 176, 20, 3, 1, 1, 0.0F, -0.225F, -0.35F, -2.5F, 4.9F, -2.55F, 0.0F, 0.0F, -0.3491F);
        add(body, "c4", 212, 0, 1, 4, 1, -0.1F, 0.2F, -0.35F, -0.65F, 3.6F, -2.75F, 0.0F, 0.0F, -0.2443F);
        add(body, "c5", 184, 20, 5, 1, 1, -0.1F, -0.1F, -0.35F, 2.3F, 1.5F, -2.75F, 0.0F, 0.0F, -0.4887F);
        add(body, "c6", 196, 20, 4, 1, 1, -0.2F, -0.175F, -0.35F, 3.0F, 3.3F, -2.75F, 0.0F, 0.0F, -0.2094F);
        add(body, "c7", 206, 20, 3, 1, 1, 0.0F, -0.225F, -0.35F, 2.5F, 4.9F, -2.55F, 0.0F, 0.0F, 0.3491F);
        add(body, "c8", 216, 0, 1, 4, 1, -0.1F, 0.2F, -0.35F, 0.65F, 3.6F, -2.75F, 0.0F, 0.0F, 0.2443F);
        add(body, "c9", 52, 20, 2, 2, 1, -0.15F, -0.05F, -0.35F, 0.0F, 2.6F, -2.8F, 0.0F, 0.0F, 0.0F);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        add(right_arm, "c0", 68, 0, 5, 12, 5, -0.15F, 0.2F, -0.15F, -1.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c1", 172, 0, 5, 3, 5, 0.1F, -0.1F, 0.1F, -1.2F, -0.9F, 0.0F, 0.0F, 0.0F, -0.1047F);
        add(right_arm, "c2", 58, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, -3.0F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        add(right_arm, "c3", 66, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, -1.4F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        add(right_arm, "c4", 74, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, 0.2F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        add(left_arm, "c0", 88, 0, 5, 12, 5, -0.15F, 0.2F, -0.15F, 1.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(left_arm, "c1", 192, 0, 5, 3, 5, 0.1F, -0.1F, 0.1F, 1.2F, -0.9F, 0.0F, 0.0F, 0.0F, 0.1047F);
        add(left_arm, "c2", 62, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, 3.0F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        add(left_arm, "c3", 70, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, 1.4F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        add(left_arm, "c4", 78, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, -0.2F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        add(right_leg, "c0", 108, 0, 5, 12, 5, -0.2F, 0.1F, -0.15F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        add(left_leg, "c0", 128, 0, 5, 12, 5, -0.2F, 0.1F, -0.15F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition lightGlow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        add(head, "c0", 238, 0, 4, 2, 1, -0.2F, -0.15F, -0.3F, -2.3F, -5.1F, -4.95F, 0.0F, 0.0F, 0.4189F);
        add(head, "c1", 82, 20, 2, 1, 1, 0.0F, 0.15F, -0.3F, -3.35F, -6.0F, -4.97F, 0.0F, 0.0F, 0.6632F);
        add(head, "c2", 0, 20, 4, 2, 1, -0.2F, -0.15F, -0.3F, 2.3F, -5.1F, -4.95F, 0.0F, 0.0F, -0.4189F);
        add(head, "c3", 100, 20, 2, 1, 1, 0.0F, 0.15F, -0.3F, 3.35F, -6.0F, -4.97F, 0.0F, 0.0F, -0.6632F);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition axe() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        add(right_arm, "c0", 4, 0, 3, 7, 3, -0.1F, 0.0F, -0.1F, -1.4F, 14.2F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c1", 32, 0, 2, 4, 2, 0.1F, 0.0F, 0.1F, -1.4F, 18.6F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c2", 22, 0, 2, 4, 3, -0.1F, 0.2F, 0.2F, -1.4F, 17.4F, -2.6F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c3", 16, 0, 1, 8, 2, 0.2F, 0.2F, 0.1F, -1.4F, 17.4F, -5.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c4", 0, 0, 1, 11, 1, -0.1F, -0.2F, 0.0F, -1.4F, 17.4F, -6.4F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c5", 58, 0, 1, 1, 2, -0.1F, 0.0F, 0.1F, -1.4F, 12.6F, -6.0F, -0.6109F, 0.0F, 0.0F);
        add(right_arm, "c6", 64, 0, 1, 1, 2, -0.1F, 0.0F, 0.1F, -1.4F, 22.2F, -6.0F, 0.6109F, 0.0F, 0.0F);
        add(right_arm, "c7", 40, 0, 1, 2, 3, 0.2F, 0.0F, 0.1F, -1.4F, 17.4F, 2.4F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c8", 48, 0, 2, 1, 3, 0.05F, -0.05F, 0.0F, -1.4F, 17.4F, -2.6F, 0.0F, 0.0F, 0.0F);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition axeGlow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition blade() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        add(right_arm, "c0", 12, 0, 3, 4, 4, 0.1F, -0.2F, 0.1F, -1.4F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c1", 0, 0, 1, 9, 3, 0.1F, 0.0F, 0.2F, -1.4F, 18.4F, -0.3F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c2", 8, 0, 1, 9, 1, -0.15F, 0.0F, -0.05F, -1.4F, 18.4F, -2.3F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c3", 32, 0, 1, 3, 2, 0.0F, -0.2F, 0.0F, -1.4F, 23.4F, -0.9F, 0.3491F, 0.0F, 0.0F);
        add(right_arm, "c4", 26, 0, 2, 7, 1, -0.25F, 0.0F, -0.15F, -1.4F, 18.0F, -0.3F, 0.0F, 0.0F, 0.0F);
        add(right_arm, "c5", 38, 0, 1, 3, 1, -0.05F, 0.0F, 0.0F, -1.4F, 15.0F, 2.0F, 0.6109F, 0.0F, 0.0F);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition bladeGlow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    private static void add(PartDefinition parent, String name, int u, int v, int w, int h, int d,
                            float gx, float gy, float gz, float x, float y, float z,
                            float rx, float ry, float rz) {
        parent.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v)
                        .addBox(-w / 2F, -h / 2F, -d / 2F, w, h, d, new CubeDeformation(gx, gy, gz)),
                PartPose.offsetAndRotation(x, y, z, rx, ry, rz));
    }
}
