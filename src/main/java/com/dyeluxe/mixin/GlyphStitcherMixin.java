package com.dyeluxe.mixin;

import com.dyeluxe.badge.SmoothPictures;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.font.GlyphStitcher;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GlyphStitcher.class)
abstract class GlyphStitcherMixin {
	@WrapOperation(method = "stitch", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureManager;register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/AbstractTexture;)V"))
	private void dyeluxe$smoothBadges(TextureManager textures, Identifier name, AbstractTexture sheet, Operation<Void> register) {
		if (SmoothPictures.isBadgeSheet(name)) {
			((AbstractTextureAccessor) sheet).dyeluxe$setSampler(SmoothPictures.sampler());
			SmoothPictures.remember(sheet.getTextureView());
		}
		register.call(textures, name, sheet);
	}
}
