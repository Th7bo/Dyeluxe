package com.dyeluxe.mixin;

import com.dyeluxe.badge.SmoothPictures;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.font.FontTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FontTexture.class)
abstract class FontTextureMixin extends AbstractTexture {
	@ModifyExpressionValue(method = "add", at = @At(value = "CONSTANT", args = "floatValue=0.01"))
	private float dyeluxe$stayInsideBadges(float edge) {
		return SmoothPictures.contains(getTextureView()) ? SmoothPictures.HALF_PIXEL : edge;
	}
}
