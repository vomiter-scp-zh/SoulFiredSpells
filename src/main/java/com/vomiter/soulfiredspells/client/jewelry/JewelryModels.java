package com.vomiter.soulfiredspells.client.jewelry;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

final class JewelryModels {
    private JewelryModels() {}

    public static LayerDefinition necklace() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition necklace = partdefinition.addOrReplaceChild("necklace", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(6, 16).addBox(-0.5F, -21.0F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 16).addBox(-1.0F, -21.5F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }


}
