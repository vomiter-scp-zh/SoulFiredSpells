package com.vomiter.soulfiredspells.mixin.client;

import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.atlas.SpriteResourceLoader;
import net.minecraft.client.renderer.texture.atlas.SpriteSourceList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Mixin(SpriteSourceList.class)
public abstract class SpriteResourceLoaderMixin implements SoulFireTextures.ISprites {
    @Unique
    private static final ResourceLocation SOULFIREDSPELLS_BLOCK_ATLAS_INFO =
            ResourceLocation.fromNamespaceAndPath("minecraft", "blocks");

    @Unique
    private static final ResourceLocation SOULFIREDSPELLS_PARTICLE_ATLAS_INFO =
            ResourceLocation.fromNamespaceAndPath("minecraft", "particles");

    @Unique
    private ResourceLocation SOULFIREDSPELLS_SELF_ATLAS_INFO = null;

    @Override
    public void soulFiredSpells$setId(ResourceLocation id) {
        SOULFIREDSPELLS_SELF_ATLAS_INFO = id;
    }

    @Inject(method = "load", at = @At("RETURN"))
    private static void sfs$markAtlasLoader(
            ResourceManager resourceManager,
            ResourceLocation atlasInfoId,
            CallbackInfoReturnable<SpriteSourceList> cir
    ) {
        var self = (SoulFireTextures.ISprites)cir.getReturnValue();
        self.soulFiredSpells$setId(atlasInfoId);
    }

    @Inject(method = "list", at = @At("RETURN"), cancellable = true)
    private void sfs$addRecoloredSprites(
            ResourceManager resourceManager,
            CallbackInfoReturnable<List<Function<SpriteResourceLoader, SpriteContents>>> cir
    ) {
        List<String> spriteIds;
        if (SOULFIREDSPELLS_PARTICLE_ATLAS_INFO.equals(SOULFIREDSPELLS_SELF_ATLAS_INFO)) {
            spriteIds = SoulFireTextures.PARTICLE_SPRITES;
        } else if (SOULFIREDSPELLS_BLOCK_ATLAS_INFO.equals(SOULFIREDSPELLS_SELF_ATLAS_INFO)) {
            spriteIds = SoulFireTextures.BLOCK_ITEM_SPRITES;
        } else {
            return;
        }

        List<Function<SpriteResourceLoader, SpriteContents>> sprites =
                new ArrayList<>(cir.getReturnValue());
        sprites.addAll(SoulFireTextures.spritesRecolor(resourceManager, spriteIds));
        cir.setReturnValue(sprites);
    }
}
