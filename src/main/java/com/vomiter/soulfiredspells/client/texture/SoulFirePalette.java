package com.vomiter.soulfiredspells.client.texture;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.util.Mth;

/** Vanilla 1.21.1 fire -> soul fire pixel conversion + #622223 -> #0D094D. */
public final class SoulFirePalette {
    private SoulFirePalette() {
    }

    /** Converts packed ABGR as used by NativeImage#getPixelRGBA in Minecraft 1.21.1. */
    public static int recolorAbgr(int pixel) {
        int alpha = pixel & 0xFF000000;
        if (alpha == 0) {
            return pixel;
        }

        int red = pixel & 0xFF;
        int green = (pixel >>> 8) & 0xFF;
        int blue = (pixel >>> 16) & 0xFF;
        int outRed = channel(0.1366 * red + 0.0863 * green
                + 0.9557 * blue - 36.7683);
        int outGreen = channel(1.2915 * red + 0.3849 * green
                - 0.1997 * blue - 123.6629);
        outGreen -= Math.round(0.2f * Math.max(0, outGreen - outRed));
        //original algorithm makes particles too greenish
        int outBlue = channel(0.3186 * red + 0.8436 * green
                - 0.2821 * blue + 26.9677);
        return alpha | (outBlue << 16) | (outGreen << 8) | outRed;
    }

    /** Recolors this owned image in place; any animation frames are converted together. */
    public static void recolor(NativeImage image) {
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                image.setPixelRGBA(x, y, recolorAbgr(image.getPixelRGBA(x, y)));
            }
        }
    }

    private static int channel(double value) {
        return (int) Mth.clamp(Math.round(value), 0, 255);
    }
}
