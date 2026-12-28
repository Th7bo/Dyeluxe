package com.dyeluxe.mixin;

import com.dyeluxe.totem.PopItems;
import com.dyeluxe.totem.VanillaPop;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
//? if >=26.3 {
import net.minecraft.client.renderer.state.level.PlayerRenderState;
//?} else {
/*import com.dyeluxe.mixin.legacy.ScreenEffectRendererAccessor;
*///?}

@Mixin(ScreenEffectRenderer.class)
abstract class ScreenEffectRendererMixin {
	//? if >=26.3 {
	@WrapMethod(method = "renderItemActivationAnimation")
	private void dyeluxe$drawPop(PlayerRenderState state, PoseStack pose, float partial,
			SubmitNodeCollector collector, Operation<Void> original) {
		PopItems.draw(new VanillaPop(state, partial, collector, original), pose);
	}
	//?} else {
	/*@WrapMethod(method = "renderItemActivationAnimation")
	private void dyeluxe$drawPop(PoseStack pose, float partial, SubmitNodeCollector collector, Operation<Void> original) {
		PopItems.draw(new VanillaPop((ScreenEffectRendererAccessor) this, partial, collector, original), pose);
	}
	*///?}
}
