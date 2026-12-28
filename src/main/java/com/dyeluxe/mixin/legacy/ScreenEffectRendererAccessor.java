//? if <26.3 {
/*package com.dyeluxe.mixin.legacy;

import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ScreenEffectRenderer.class)
public interface ScreenEffectRendererAccessor {
	@Accessor("itemActivationItem")
	ItemStack dyeluxe$item();

	@Accessor("itemActivationItem")
	void dyeluxe$setItem(ItemStack stack);

	@Accessor("itemActivationTicks")
	int dyeluxe$ticks();

	@Accessor("itemActivationOffX")
	float dyeluxe$offX();

	@Accessor("itemActivationOffY")
	float dyeluxe$offY();
}
*///?}
