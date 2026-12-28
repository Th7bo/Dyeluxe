package com.dyeluxe.mixin;

import com.dyeluxe.totem.TotemPop;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.item.ItemStack;
//? if >=26.3 {
import net.minecraft.client.player.LocalPlayer;
//?} else {
/*import net.minecraft.client.renderer.GameRenderer;
*///?}

//? if >=26.3 {
@Mixin(LocalPlayer.class)
//?} else {
/*@Mixin(GameRenderer.class)
*///?}
abstract class ItemActivationMixin {
	@Inject(method = "displayItemActivation", at = @At("HEAD"))
	private void dyeluxe$popStarts(ItemStack stack, CallbackInfo callback) {
		TotemPop.onActivation();
	}
}
