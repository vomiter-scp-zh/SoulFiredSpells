package com.vomiter.soulfiredspells.client.texture;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.atlas.SpriteResourceLoader;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Generated parallel textures*/
public final class SoulFireTextures {

    private SoulFireTextures() {
    }

    private static final class PaletteTexture extends SimpleTexture {
        private PaletteTexture(ResourceLocation source) {
            super(source);
        }

        @Override
        protected @NotNull TextureImage getTextureImage(@NotNull ResourceManager resources) {
            TextureImage texture = super.getTextureImage(resources);
            try {
                NativeImage image = texture.getImage();
                SoulFirePalette.recolor(image);
            } catch (IOException exception) {
                return new TextureImage(exception);
            }
            return texture;
        }
    }

    /**
     * Resolves a standalone texture file, including its textures/ prefix and .png suffix.
     * An unavailable source returns the original location.
     */
    public static ResourceLocation texture(ResourceLocation original) {
        RenderSystem.assertOnRenderThreadOrInit();
        Minecraft client = Minecraft.getInstance();
        TextureManager textures = client.getTextureManager();
        ResourceLocation generated = ResourceLocation.fromNamespaceAndPath(
                SoulFiredSpells.MODID, "textures/soul_fire/" + original.getNamespace() + "/"
                        + original.getPath().substring("textures/".length()));
        if (registerGeneratedTexture(original, generated)){
            return textures.getTexture(generated, null) instanceof PaletteTexture ? generated : original;
        }

        if (textures.getTexture(generated, null) instanceof PaletteTexture) {
            return generated;
        }

        return original;
    }

    /**Return false when it has been registered or could not find original. */
    public static boolean registerGeneratedTexture(ResourceLocation original, ResourceLocation generated){
        RenderSystem.assertOnRenderThreadOrInit();
        Minecraft client = Minecraft.getInstance();
        TextureManager textures = client.getTextureManager();
        if (textures.getTexture(generated, null) instanceof PaletteTexture
                || client.getResourceManager().getResource(original).isEmpty()) {
            return false;
        }
        textures.register(generated, new PaletteTexture(original));
        return true;
    }

    /** Source and generated sprite IDs are atlas IDs: there is no textures/ prefix or .png suffix. */
    public static ResourceLocation spriteId(ResourceLocation original) {
        return ResourceLocation.fromNamespaceAndPath(
                SoulFiredSpells.MODID, "soul_fire/" + original.getNamespace() + "/" + original.getPath());
    }

    public static List<Function<SpriteResourceLoader, SpriteContents>> spritesRecolor(
            ResourceManager resourceManager, List<String> spriteIds) {
        return spriteIds.stream().map(ResourceLocation::parse).map(
                id -> (Function<SpriteResourceLoader, SpriteContents>)
                        spriteLoader -> spriteRecolor(resourceManager, id))
                .toList();
    }

    public static SpriteContents spriteRecolor(
            ResourceManager resourceManager,
            ResourceLocation originalSpriteId
    ) {
        ResourceLocation textureFile = ResourceLocation.fromNamespaceAndPath(
                originalSpriteId.getNamespace(),
                "textures/" + originalSpriteId.getPath() + ".png"
        );

        return resourceManager.getResource(textureFile)
                .map(resource -> {
                    SpriteContents contents = SpriteLoader.loadSprite(
                            spriteId(originalSpriteId), resource
                    );
                    if (contents != null) {
                        SoulFirePalette.recolor(contents.getOriginalImage());
                    }
                    return contents;
                }).orElse(null);
    }

    /*
    public static SpriteContents spriteRecolor(
            ResourceManager resourceManager,
            SpriteResourceLoader spriteLoader,
            ResourceLocation originalSpriteId
    ){
        ResourceLocation textureFile = ResourceLocation.fromNamespaceAndPath(
                originalSpriteId.getNamespace(),
                "textures/" + originalSpriteId.getPath() + ".png"
        );
        var resource = resourceManager.getResource(textureFile);
        return resource.map(value -> spriteLoader.loadSprite(
                spriteId(originalSpriteId),
                value,
                (id, size, image, metadata) -> {
                    SoulFirePalette.recolor(image);
                    return new SpriteContents(id, size, image, metadata);
                })).orElse(null);
    }

     */

    public static final List<String> BLOCK_ITEM_SPRITES = List.of(
            "irons_spellbooks:item/scroll_fire"
    );

    public static final List<String> PARTICLE_SPRITES = new ArrayList<>(List.of(
            "irons_spellbooks:particle/dragon_fire_1",
            "irons_spellbooks:particle/dragon_fire_2",
            "irons_spellbooks:particle/dragon_fire_3",
            "irons_spellbooks:particle/dragon_fire_4",
            "irons_spellbooks:particle/dragon_fire_5",
            "irons_spellbooks:particle/dragon_fire_6",
            "irons_spellbooks:particle/dragon_fire_7",
            "irons_spellbooks:particle/dragon_fire_8",
            "irons_spellbooks:particle/flame_strike_1",
            "irons_spellbooks:particle/flame_strike_2",
            "irons_spellbooks:particle/flame_strike_3",
            "irons_spellbooks:particle/flame_strike_4",
            "irons_spellbooks:particle/fiery_smoke_0",
            "irons_spellbooks:particle/fiery_smoke_1",
            "irons_spellbooks:particle/fiery_smoke_2",
            "irons_spellbooks:particle/fiery_smoke_3",
            "irons_spellbooks:particle/fiery_smoke_4",
            "irons_spellbooks:particle/fiery_smoke_5",
            "irons_spellbooks:particle/fiery_smoke_6",
            "irons_spellbooks:particle/fiery_smoke_7",
            "irons_spellbooks:particle/fiery_smoke_8",
            "irons_spellbooks:particle/fiery_smoke_9",
            "minecraft:particle/flame",
            "minecraft:particle/lava"
    ));

    public interface ISprites {
        @Unique
        void soulFiredSpells$setId(ResourceLocation id);
    }
}
