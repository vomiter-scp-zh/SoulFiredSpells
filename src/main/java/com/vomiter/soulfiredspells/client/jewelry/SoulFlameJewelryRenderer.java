package com.vomiter.soulfiredspells.client.jewelry;

import com.mojang.blaze3d.vertex.PoseStack;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public final class SoulFlameJewelryRenderer implements ICurioRenderer {
    private static final RenderType LAYER = RenderType.entityCutoutNoCull(ResourceLocation.fromNamespaceAndPath(
            SoulFiredSpells.MODID, "textures/entity/soul_flame_necklace.png"));

    public static SoulFlameJewelryRenderer necklace() {
        return new SoulFlameJewelryRenderer();
    }

    static ModelPart necklace = null;
    private ModelPart getNecklace(){
        if (necklace != null) return necklace;
        necklace = JewelryModels.necklace().bakeRoot();
        return necklace;
    }


    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(
            ItemStack stack, SlotContext slot, PoseStack pose, RenderLayerParent<T, M> parent,
            MultiBufferSource buffers, int light, float limbSwing, float limbSwingAmount,
            float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(parent.getModel() instanceof PlayerModel<?> playerModel) || !playerModel.body.visible) {
            return;
        }

        ModelPart model = getNecklace();
        pose.pushPose();
        playerModel.body.translateAndRotate(pose);
        model.render(pose, buffers.getBuffer(LAYER), light, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }
}
