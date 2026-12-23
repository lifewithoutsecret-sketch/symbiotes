package com.symbiotes.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Сгенерировано tools/gen_model.py, руками не править. */
public final class SuitGeometry {
    public static LayerDefinition heavy() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        head(root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO), false, true);
        body(root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO), false, true);
        right_arm(root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO), false, true);
        left_arm(root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO), false, true);
        right_leg(root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO), false, true);
        left_leg(root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO), false, true);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition heavyGlow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        head(root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO), true, true);
        body(root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO), true, true);
        right_arm(root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO), true, true);
        left_arm(root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO), true, true);
        right_leg(root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO), true, true);
        left_leg(root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO), true, true);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition light() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        head(root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO), false, false);
        body(root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO), false, false);
        right_arm(root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO), false, false);
        left_arm(root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO), false, false);
        right_leg(root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO), false, false);
        left_leg(root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO), false, false);
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition lightGlow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        head(root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO), true, false);
        body(root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO), true, false);
        right_arm(root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO), true, false);
        left_arm(root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO), true, false);
        right_leg(root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO), true, false);
        left_leg(root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO), true, false);
        return LayerDefinition.create(mesh, 256, 256);
    }

    private static void head(PartDefinition p, boolean glow, boolean heavy) {
        if (!glow && heavy) {
            add(p, "c0", 0, 0, 10, 10, 10, -0.2F, -0.2F, -0.2F, 0.0F, -4.1F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 48, 42, 5, 1, 1, -0.2F, 0.1F, 0.05F, -2.4F, -6.9F, -4.9F, 0.0F, 0.0F, 0.4189F);
            add(p, "c2", 180, 20, 2, 4, 4, -0.2F, -0.2F, -0.2F, -4.5F, -1.6F, -3.4F, 0.0F, 0.0F, -0.2094F);
            add(p, "c3", 66, 42, 5, 1, 1, -0.2F, 0.1F, 0.05F, 2.4F, -6.9F, -4.9F, 0.0F, 0.0F, -0.4189F);
            add(p, "c4", 192, 20, 2, 4, 4, -0.2F, -0.2F, -0.2F, 4.5F, -1.6F, -3.4F, 0.0F, 0.0F, 0.2094F);
            add(p, "c5", 84, 37, 8, 3, 1, -0.1F, -0.05F, -0.3F, 0.0F, -1.25F, -4.82F, 0.0F, 0.0F, 0.0F);
            add(p, "c6", 78, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, -3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c7", 162, 37, 1, 2, 1, -0.125F, -0.15F, -0.275F, -1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c8", 82, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, -0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c9", 86, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, 0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c10", 166, 37, 1, 2, 1, -0.125F, -0.15F, -0.275F, 1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c11", 90, 42, 1, 1, 1, -0.125F, 0.075F, -0.275F, 3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c12", 94, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, -2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c13", 98, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, -1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c14", 102, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, 0.0F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c15", 106, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, 1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c16", 110, 42, 1, 1, 1, -0.125F, 0.025F, -0.275F, 2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c17", 170, 37, 9, 1, 2, -0.2F, 0.15F, 0.0F, 0.0F, 0.65F, -4.3F, 0.0F, 0.0F, 0.0F);
            add(p, "c18", 192, 37, 2, 2, 1, 0.0F, 0.2F, -0.2F, 0.45F, 0.2F, -5.55F, -0.1396F, 0.0F, 0.0F);
            add(p, "c19", 198, 37, 2, 2, 1, -0.25F, 0.1F, -0.25F, 0.8F, 2.1F, -5.9F, -0.2443F, 0.0F, -0.2094F);
            add(p, "c20", 218, 0, 2, 1, 8, 0.1F, 0.2F, 0.1F, 0.0F, -9.3F, -0.6F, 0.0F, 0.0F, 0.0F);
            add(p, "c21", 204, 20, 2, 1, 7, -0.2F, 0.2F, -0.2F, -3.4F, -9.1F, 0.4F, 0.0F, 0.0F, -0.3142F);
            add(p, "c22", 222, 20, 2, 1, 7, -0.2F, 0.2F, -0.2F, 3.4F, -9.1F, 0.4F, 0.0F, 0.0F, 0.3142F);
        }
        if (glow && heavy) {
            add(p, "c0", 142, 37, 4, 2, 1, -0.2F, -0.15F, -0.3F, -2.3F, -5.1F, -4.95F, 0.0F, 0.0F, 0.4189F);
            add(p, "c1", 42, 42, 2, 1, 1, 0.0F, 0.15F, -0.3F, -3.35F, -6.0F, -4.97F, 0.0F, 0.0F, 0.6632F);
            add(p, "c2", 152, 37, 4, 2, 1, -0.2F, -0.15F, -0.3F, 2.3F, -5.1F, -4.95F, 0.0F, 0.0F, -0.4189F);
            add(p, "c3", 60, 42, 2, 1, 1, 0.0F, 0.15F, -0.3F, 3.35F, -6.0F, -4.97F, 0.0F, 0.0F, -0.6632F);
        }
        if (!glow && !heavy) {
            add(p, "c0", 0, 0, 10, 10, 10, -0.2F, -0.2F, -0.2F, 0.0F, -4.1F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 88, 20, 5, 1, 1, -0.2F, 0.1F, 0.05F, -2.4F, -6.9F, -4.9F, 0.0F, 0.0F, 0.4189F);
            add(p, "c2", 148, 0, 2, 4, 4, -0.2F, -0.2F, -0.2F, -4.5F, -1.6F, -3.4F, 0.0F, 0.0F, -0.2094F);
            add(p, "c3", 106, 20, 5, 1, 1, -0.2F, 0.1F, 0.05F, 2.4F, -6.9F, -4.9F, 0.0F, 0.0F, -0.4189F);
            add(p, "c4", 160, 0, 2, 4, 4, -0.2F, -0.2F, -0.2F, 4.5F, -1.6F, -3.4F, 0.0F, 0.0F, 0.2094F);
            add(p, "c5", 220, 0, 8, 3, 1, -0.1F, -0.05F, -0.3F, 0.0F, -1.25F, -4.82F, 0.0F, 0.0F, 0.0F);
            add(p, "c6", 118, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, -3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c7", 10, 20, 1, 2, 1, -0.125F, -0.15F, -0.275F, -1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c8", 122, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, -0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c9", 126, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, 0.65F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c10", 14, 20, 1, 2, 1, -0.125F, -0.15F, -0.275F, 1.9F, -1.8F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c11", 130, 20, 1, 1, 1, -0.125F, 0.075F, -0.275F, 3.1F, -2.05F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c12", 134, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, -2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c13", 138, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, -1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c14", 142, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, 0.0F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c15", 146, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, 1.3F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c16", 150, 20, 1, 1, 1, -0.125F, 0.025F, -0.275F, 2.6F, -0.3F, -5.15F, 0.0F, 0.0F, 0.0F);
            add(p, "c17", 18, 20, 9, 1, 2, -0.2F, 0.15F, 0.0F, 0.0F, 0.65F, -4.3F, 0.0F, 0.0F, 0.0F);
            add(p, "c18", 40, 20, 2, 2, 1, 0.0F, 0.2F, -0.2F, 0.45F, 0.2F, -5.55F, -0.1396F, 0.0F, 0.0F);
            add(p, "c19", 46, 20, 2, 2, 1, -0.25F, 0.1F, -0.25F, 0.8F, 2.1F, -5.9F, -0.2443F, 0.0F, -0.2094F);
        }
        if (glow && !heavy) {
            add(p, "c0", 238, 0, 4, 2, 1, -0.2F, -0.15F, -0.3F, -2.3F, -5.1F, -4.95F, 0.0F, 0.0F, 0.4189F);
            add(p, "c1", 82, 20, 2, 1, 1, 0.0F, 0.15F, -0.3F, -3.35F, -6.0F, -4.97F, 0.0F, 0.0F, 0.6632F);
            add(p, "c2", 0, 20, 4, 2, 1, -0.2F, -0.15F, -0.3F, 2.3F, -5.1F, -4.95F, 0.0F, 0.0F, -0.4189F);
            add(p, "c3", 100, 20, 2, 1, 1, 0.0F, 0.15F, -0.3F, 3.35F, -6.0F, -4.97F, 0.0F, 0.0F, -0.6632F);
        }
    }

    private static void body(PartDefinition p, boolean glow, boolean heavy) {
        if (!glow && heavy) {
            add(p, "c0", 40, 0, 11, 6, 6, 0.2F, 0.1F, 0.2F, 0.0F, 2.7F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 0, 20, 9, 4, 5, 0.1F, -0.1F, 0.2F, 0.0F, 7.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c2", 0, 37, 6, 4, 1, -0.25F, 0.1F, -0.05F, -2.85F, 2.3F, -3.25F, 0.0F, 0.0F, 0.1222F);
            add(p, "c3", 176, 29, 5, 2, 5, -0.2F, 0.2F, 0.2F, -4.3F, -0.1F, 0.5F, 0.0F, 0.0F, -0.384F);
            add(p, "c4", 28, 20, 1, 4, 5, 0.1F, 0.1F, -0.1F, -4.7F, 7.4F, -0.2F, 0.0F, 0.0F, -0.2094F);
            add(p, "c5", 114, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, -1.55F, 6.3F, -2.85F, 0.0F, 0.0F, 0.1047F);
            add(p, "c6", 122, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, -1.55F, 8.0F, -2.85F, 0.0F, 0.0F, 0.1047F);
            add(p, "c7", 130, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, -1.55F, 9.7F, -2.85F, 0.0F, 0.0F, 0.1047F);
            add(p, "c8", 14, 37, 6, 4, 1, -0.25F, 0.1F, -0.05F, 2.85F, 2.3F, -3.25F, 0.0F, 0.0F, -0.1222F);
            add(p, "c9", 196, 29, 5, 2, 5, -0.2F, 0.2F, 0.2F, 4.3F, -0.1F, 0.5F, 0.0F, 0.0F, 0.384F);
            add(p, "c10", 40, 20, 1, 4, 5, 0.1F, 0.1F, -0.1F, 4.7F, 7.4F, -0.2F, 0.0F, 0.0F, 0.2094F);
            add(p, "c11", 138, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, 1.55F, 6.3F, -2.85F, 0.0F, 0.0F, -0.1047F);
            add(p, "c12", 146, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, 1.55F, 8.0F, -2.85F, 0.0F, 0.0F, -0.1047F);
            add(p, "c13", 154, 42, 3, 1, 1, -0.1F, 0.225F, -0.05F, 1.55F, 9.7F, -2.85F, 0.0F, 0.0F, -0.1047F);
            add(p, "c14", 216, 29, 9, 2, 5, 0.0F, 0.0F, 0.1F, 0.0F, 11.1F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c15", 0, 29, 8, 6, 2, 0.2F, -0.2F, -0.2F, 0.0F, 3.0F, 3.6F, 0.0F, 0.0F, 0.0F);
            add(p, "c16", 28, 37, 1, 1, 4, 0.1F, 0.1F, -0.2F, 0.0F, 0.6F, 5.0F, 0.4887F, 0.0F, 0.0F);
            add(p, "c17", 38, 37, 1, 1, 4, 0.1F, 0.1F, 0.1F, 0.0F, 3.2F, 5.3F, 0.4887F, 0.0F, 0.0F);
            add(p, "c18", 102, 37, 1, 1, 3, 0.1F, 0.1F, 0.1F, 0.0F, 6.0F, 4.4F, 0.4887F, 0.0F, 0.0F);
            add(p, "c19", 204, 37, 1, 1, 2, 0.1F, 0.1F, 0.2F, 0.0F, 8.6F, 3.6F, 0.4887F, 0.0F, 0.0F);
            add(p, "c20", 162, 42, 5, 1, 1, -0.1F, -0.1F, -0.35F, -2.3F, 1.5F, -4.1F, 0.0F, 0.0F, 0.4887F);
            add(p, "c21", 174, 42, 4, 1, 1, -0.2F, -0.175F, -0.35F, -3.0F, 3.3F, -4.1F, 0.0F, 0.0F, 0.2094F);
            add(p, "c22", 184, 42, 3, 1, 1, 0.0F, -0.225F, -0.35F, -2.5F, 4.9F, -4.1F, 0.0F, 0.0F, -0.3491F);
            add(p, "c23", 48, 37, 1, 4, 1, -0.1F, 0.2F, -0.35F, -0.65F, 3.6F, -4.1F, 0.0F, 0.0F, -0.2443F);
            add(p, "c24", 192, 42, 5, 1, 1, -0.1F, -0.1F, -0.35F, 2.3F, 1.5F, -4.1F, 0.0F, 0.0F, -0.4887F);
            add(p, "c25", 204, 42, 4, 1, 1, -0.2F, -0.175F, -0.35F, 3.0F, 3.3F, -4.1F, 0.0F, 0.0F, -0.2094F);
            add(p, "c26", 214, 42, 3, 1, 1, 0.0F, -0.225F, -0.35F, 2.5F, 4.9F, -4.1F, 0.0F, 0.0F, 0.3491F);
            add(p, "c27", 52, 37, 1, 4, 1, -0.1F, 0.2F, -0.35F, 0.65F, 3.6F, -4.1F, 0.0F, 0.0F, 0.2443F);
            add(p, "c28", 210, 37, 2, 2, 1, -0.15F, -0.05F, -0.35F, 0.0F, 2.6F, -4.15F, 0.0F, 0.0F, 0.0F);
        }
        if (!glow && !heavy) {
            add(p, "c0", 40, 0, 9, 12, 5, -0.2F, 0.1F, -0.1F, 0.0F, 5.9F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 154, 20, 5, 1, 1, -0.1F, -0.1F, -0.35F, -2.3F, 1.5F, -2.75F, 0.0F, 0.0F, 0.4887F);
            add(p, "c2", 166, 20, 4, 1, 1, -0.2F, -0.175F, -0.35F, -3.0F, 3.3F, -2.75F, 0.0F, 0.0F, 0.2094F);
            add(p, "c3", 176, 20, 3, 1, 1, 0.0F, -0.225F, -0.35F, -2.5F, 4.9F, -2.55F, 0.0F, 0.0F, -0.3491F);
            add(p, "c4", 212, 0, 1, 4, 1, -0.1F, 0.2F, -0.35F, -0.65F, 3.6F, -2.75F, 0.0F, 0.0F, -0.2443F);
            add(p, "c5", 184, 20, 5, 1, 1, -0.1F, -0.1F, -0.35F, 2.3F, 1.5F, -2.75F, 0.0F, 0.0F, -0.4887F);
            add(p, "c6", 196, 20, 4, 1, 1, -0.2F, -0.175F, -0.35F, 3.0F, 3.3F, -2.75F, 0.0F, 0.0F, -0.2094F);
            add(p, "c7", 206, 20, 3, 1, 1, 0.0F, -0.225F, -0.35F, 2.5F, 4.9F, -2.55F, 0.0F, 0.0F, 0.3491F);
            add(p, "c8", 216, 0, 1, 4, 1, -0.1F, 0.2F, -0.35F, 0.65F, 3.6F, -2.75F, 0.0F, 0.0F, 0.2443F);
            add(p, "c9", 52, 20, 2, 2, 1, -0.15F, -0.05F, -0.35F, 0.0F, 2.6F, -2.8F, 0.0F, 0.0F, 0.0F);
        }
    }

    private static void right_arm(PartDefinition p, boolean glow, boolean heavy) {
        if (!glow && heavy) {
            add(p, "c0", 74, 0, 7, 4, 7, -0.2F, 0.2F, -0.2F, -1.7F, -0.7F, 0.0F, 0.0F, 0.0F, -0.1047F);
            add(p, "c1", 20, 29, 7, 1, 7, 0.0F, 0.05F, 0.0F, -1.8F, 1.5F, 0.0F, 0.0F, 0.0F, -0.1047F);
            add(p, "c2", 110, 37, 1, 3, 1, 0.15F, -0.1F, 0.15F, -2.6F, -3.5F, -1.4F, 0.0F, 0.0F, -0.4189F);
            add(p, "c3", 216, 37, 1, 2, 1, 0.1F, 0.2F, 0.1F, -3.8F, -2.8F, 1.3F, 0.0F, 0.0F, -0.6981F);
            add(p, "c4", 52, 20, 5, 4, 5, 0.1F, 0.1F, 0.1F, -1.3F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c5", 130, 0, 6, 5, 6, 0.1F, 0.1F, 0.1F, -1.4F, 7.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c6", 76, 29, 7, 1, 7, -0.15F, 0.0F, -0.15F, -1.4F, 5.1F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c7", 92, 20, 6, 3, 6, -0.1F, -0.1F, -0.1F, -1.4F, 10.6F, -0.2F, 0.0F, 0.0F, 0.0F);
            add(p, "c8", 56, 37, 1, 3, 2, 0.0F, 0.1F, -0.2F, -4.7F, 7.0F, 0.6F, 0.0F, 0.0F, 0.4189F);
            add(p, "c9", 224, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, -3.0F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
            add(p, "c10", 232, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, -1.4F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
            add(p, "c11", 240, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, 0.2F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        }
        if (!glow && !heavy) {
            add(p, "c0", 68, 0, 5, 12, 5, -0.15F, 0.2F, -0.15F, -1.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 172, 0, 5, 3, 5, 0.1F, -0.1F, 0.1F, -1.2F, -0.9F, 0.0F, 0.0F, 0.0F, -0.1047F);
            add(p, "c2", 58, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, -3.0F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
            add(p, "c3", 66, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, -1.4F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
            add(p, "c4", 74, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, 0.2F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        }
    }

    private static void left_arm(PartDefinition p, boolean glow, boolean heavy) {
        if (!glow && heavy) {
            add(p, "c0", 102, 0, 7, 4, 7, -0.2F, 0.2F, -0.2F, 1.7F, -0.7F, 0.0F, 0.0F, 0.0F, 0.1047F);
            add(p, "c1", 48, 29, 7, 1, 7, 0.0F, 0.05F, 0.0F, 1.8F, 1.5F, 0.0F, 0.0F, 0.0F, 0.1047F);
            add(p, "c2", 114, 37, 1, 3, 1, 0.15F, -0.1F, 0.15F, 2.6F, -3.5F, -1.4F, 0.0F, 0.0F, 0.4189F);
            add(p, "c3", 220, 37, 1, 2, 1, 0.1F, 0.2F, 0.1F, 3.8F, -2.8F, 1.3F, 0.0F, 0.0F, 0.6981F);
            add(p, "c4", 72, 20, 5, 4, 5, 0.1F, 0.1F, 0.1F, 1.3F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c5", 154, 0, 6, 5, 6, 0.1F, 0.1F, 0.1F, 1.4F, 7.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c6", 104, 29, 7, 1, 7, -0.15F, 0.0F, -0.15F, 1.4F, 5.1F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c7", 116, 20, 6, 3, 6, -0.1F, -0.1F, -0.1F, 1.4F, 10.6F, -0.2F, 0.0F, 0.0F, 0.0F);
            add(p, "c8", 62, 37, 1, 3, 2, 0.0F, 0.1F, -0.2F, 4.7F, 7.0F, 0.6F, 0.0F, 0.0F, -0.4189F);
            add(p, "c9", 228, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, 3.0F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
            add(p, "c10", 236, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, 1.4F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
            add(p, "c11", 244, 37, 1, 2, 1, -0.05F, 0.2F, -0.05F, -0.2F, 12.3F, -2.9F, -0.3142F, 0.0F, 0.0F);
        }
        if (!glow && !heavy) {
            add(p, "c0", 88, 0, 5, 12, 5, -0.15F, 0.2F, -0.15F, 1.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 192, 0, 5, 3, 5, 0.1F, -0.1F, 0.1F, 1.2F, -0.9F, 0.0F, 0.0F, 0.0F, 0.1047F);
            add(p, "c2", 62, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, 3.0F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
            add(p, "c3", 70, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, 1.4F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
            add(p, "c4", 78, 20, 1, 2, 1, -0.05F, 0.2F, -0.05F, -0.2F, 11.0F, -2.0F, -0.3142F, 0.0F, 0.0F);
        }
    }

    private static void right_leg(PartDefinition p, boolean glow, boolean heavy) {
        if (!glow && heavy) {
            add(p, "c0", 178, 0, 5, 5, 5, -0.05F, 0.2F, 0.1F, -0.35F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 68, 37, 3, 4, 1, 0.2F, 0.0F, -0.1F, -0.6F, 2.4F, -2.7F, 0.0F, 0.0F, 0.1396F);
            add(p, "c2", 118, 37, 4, 2, 2, -0.1F, 0.2F, -0.2F, -0.2F, 5.8F, -2.8F, 0.0F, 0.0F, 0.0F);
            add(p, "c3", 248, 37, 1, 1, 2, 0.0F, 0.0F, -0.1F, -0.2F, 5.2F, -4.0F, 0.5236F, 0.0F, 0.0F);
            add(p, "c4", 140, 20, 5, 4, 5, -0.1F, 0.0F, 0.0F, -0.35F, 8.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c5", 132, 29, 5, 2, 6, 0.0F, 0.2F, 0.2F, -0.4F, 10.9F, -0.7F, 0.0F, 0.0F, 0.0F);
            add(p, "c6", 6, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, -1.8F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
            add(p, "c7", 18, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, -0.3F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
            add(p, "c8", 30, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, 1.2F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        }
        if (!glow && !heavy) {
            add(p, "c0", 108, 0, 5, 12, 5, -0.2F, 0.1F, -0.15F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        }
    }

    private static void left_leg(PartDefinition p, boolean glow, boolean heavy) {
        if (!glow && heavy) {
            add(p, "c0", 198, 0, 5, 5, 5, -0.05F, 0.2F, 0.1F, 0.35F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c1", 76, 37, 3, 4, 1, 0.2F, 0.0F, -0.1F, 0.6F, 2.4F, -2.7F, 0.0F, 0.0F, -0.1396F);
            add(p, "c2", 130, 37, 4, 2, 2, -0.1F, 0.2F, -0.2F, 0.2F, 5.8F, -2.8F, 0.0F, 0.0F, 0.0F);
            add(p, "c3", 0, 42, 1, 1, 2, 0.0F, 0.0F, -0.1F, 0.2F, 5.2F, -4.0F, 0.5236F, 0.0F, 0.0F);
            add(p, "c4", 160, 20, 5, 4, 5, -0.1F, 0.0F, 0.0F, 0.35F, 8.4F, 0.0F, 0.0F, 0.0F, 0.0F);
            add(p, "c5", 154, 29, 5, 2, 6, 0.0F, 0.2F, 0.2F, 0.4F, 10.9F, -0.7F, 0.0F, 0.0F, 0.0F);
            add(p, "c6", 12, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, 1.8F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
            add(p, "c7", 24, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, 0.3F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
            add(p, "c8", 36, 42, 1, 1, 2, -0.05F, -0.05F, -0.1F, -1.2F, 11.5F, -4.4F, 0.2094F, 0.0F, 0.0F);
        }
        if (!glow && !heavy) {
            add(p, "c0", 128, 0, 5, 12, 5, -0.2F, 0.1F, -0.15F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        }
    }

    private static void add(PartDefinition parent, String name, int u, int v, int w, int h, int d,
                            float gx, float gy, float gz, float x, float y, float z,
                            float rx, float ry, float rz) {
        parent.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v)
                        .addBox(-w / 2F, -h / 2F, -d / 2F, w, h, d, new CubeDeformation(gx, gy, gz)),
                PartPose.offsetAndRotation(x, y, z, rx, ry, rz));
    }
}
