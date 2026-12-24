package com.vomiter.soulfiredspells.mixin.client;

import com.vomiter.soulfiredspells.client.SFSClientRegistrations;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.config.SFSClientConfig;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemRenderer.class)
public class ScrollItemRendererMixin {
    @Inject(method = "getModel", at = @At("RETURN"), cancellable = true)
    private void sfs$selectSoulFireScroll(ItemStack stack, Level level, LivingEntity entity, int seed,
                                         CallbackInfoReturnable<BakedModel> cir) {
        if (!stack.is(ItemRegistry.SCROLL.get()) || !SFSClientConfig.RECOLOR_SPELL_SCROLLS.get()) {
            return;
        }

        var client = Minecraft.getInstance();
        var player = client.player;
        var spells = ISpellContainer.get(stack);
        if (player != null && spells != null
                && SoulConversionHelpers.canConvertFireMagic(spells.getSpellAtIndex(0).getSpell())
                && SoulConversionHelpers.findSoulFlameConverter(player).isPresent()) {
            cir.setReturnValue(client.getModelManager().getModel(SFSClientRegistrations.SOUL_FIRE_SCROLL_MODEL));
        }
    }
}
