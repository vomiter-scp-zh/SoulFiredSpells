package com.vomiter.soulfiredspells.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.vomiter.soulfiredspells.client.jewelry.SoulFlameJewelryRenderer;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import com.vomiter.soulfiredspells.registry.SFSItems;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import io.redspace.ironsspellbooks.entity.spells.fire_arrow.FireArrowRenderer;
import io.redspace.ironsspellbooks.entity.spells.fireball.FireballRenderer;
import io.redspace.ironsspellbooks.entity.spells.firebolt.FireboltRenderer;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireBomb;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.MagmaBallRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.jetbrains.annotations.NotNull;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

public final class ClientSoulRenderers {
    private ClientSoulRenderers() {
    }

    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SFSEntities.SOUL_FIRE_ARROW.get(), ctx -> new FireArrowRenderer(ctx){
            @Override
            public @NotNull ResourceLocation getTextureLocation(AbstractMagicProjectile entity) {
                return SoulFireTextures.texture(super.getTextureLocation(entity));
            }

            @Override
            public void render(AbstractMagicProjectile entity, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int light) {
                try(var ignored = SFSFlag.enter(true)) {
                    super.render(entity, yaw, partialTicks, poseStack, bufferSource, light);
                }
            }
        });
        event.registerEntityRenderer(SFSEntities.SOUL_FIREBALL.get(), ctx -> soulFireball(ctx, 1.25f));
        event.registerEntityRenderer(SFSEntities.SOUL_SMALL_FIREBALL.get(), ctx -> soulFireball(ctx, 0.75f));
        event.registerEntityRenderer(SFSEntities.SOUL_FIREBOLT.get(), ctx -> new FireboltRenderer(ctx) {
            @Override
            public ResourceLocation getTextureLocation(Projectile entity) {
                return SoulFireTextures.texture(super.getTextureLocation(entity));
            }
        });
        event.registerEntityRenderer(SFSEntities.SOUL_MAGMA_BALL.get(), ctx -> new MagmaBallRenderer(ctx) {
            @Override
            public @NotNull ResourceLocation getTextureLocation(FireBomb entity) {
                return SoulFireTextures.texture(super.getTextureLocation(entity));
            }
            //swirl stuffs are private so that is handled with mixin
        });

        // The original ISS client uses no-op renderers for these gameplay entities.
        event.registerEntityRenderer(SFSEntities.SOUL_FIRE_BREATH.get(), NoopRenderer::new);
        event.registerEntityRenderer(SFSEntities.SOUL_FIRE_FIELD.get(), NoopRenderer::new);
        event.registerEntityRenderer(SFSEntities.SOUL_FIRE_ERUPTION.get(), NoopRenderer::new);
        event.registerEntityRenderer(SFSEntities.SOUL_WALL_OF_FIRE.get(), NoopRenderer::new);
    }

    private static FireballRenderer soulFireball(EntityRendererProvider.Context ctx, float scale) {
        return new FireballRenderer(ctx, scale) {
            @Override
            public ResourceLocation getTextureLocation(Projectile entity) {
                return SoulFireTextures.texture(super.getTextureLocation(entity));
            }

            @Override
            public ResourceLocation getFireTextureLocation(Projectile entity) {
                return SoulFireTextures.texture(super.getFireTextureLocation(entity));
            }
        };
    }

    public static void registerCuriosRenderer(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            CuriosRendererRegistry.register(SFSItems.SOUL_FLAME_NECKLACE.get(), SoulFlameJewelryRenderer::necklace);
        });
    }
}
