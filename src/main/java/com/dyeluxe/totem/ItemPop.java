package com.dyeluxe.totem;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
//? if <26.3 {
/*import com.dyeluxe.mixin.legacy.GameRendererAccessor;
import com.dyeluxe.mixin.legacy.ScreenEffectRendererAccessor;
*///?}

/** The item vanilla is popping on the screen, as a totem does. */
public record ItemPop(boolean isActive, int ticks, float offX, float offY) {
	public static ItemPop now(Minecraft client) {
		//? if >=26.3 {
		var activation = client.player.itemActivation();
		return new ItemPop(activation.isActive(), activation.ticks(), activation.offX(), activation.offY());
		//?} else {
		/*var renderer = (ScreenEffectRendererAccessor) ((GameRendererAccessor) client.gameRenderer).dyeluxe$screenEffectRenderer();
		boolean active = renderer.dyeluxe$item() != null && renderer.dyeluxe$ticks() > 0;
		return new ItemPop(active, renderer.dyeluxe$ticks(), renderer.dyeluxe$offX(), renderer.dyeluxe$offY());
		*///?}
	}

	static void start(Minecraft client, ItemStack stack) {
		//? if >=26.3 {
		client.player.displayItemActivation(stack);
		//?} else {
		/*client.gameRenderer.displayItemActivation(stack);
		*///?}
	}
}
