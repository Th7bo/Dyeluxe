package com.dyeluxe.totem;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;
//? if >=26.3 {
import net.minecraft.client.renderer.state.level.PlayerRenderState;
//?} else {
/*import com.dyeluxe.mixin.legacy.ScreenEffectRendererAccessor;
*///?}

/** Vanilla's drawing of the popping item. The item can be swapped between draws. */
public final class VanillaPop {
	private final float partial;
	private final SubmitNodeCollector collector;
	private final Operation<Void> vanilla;
	//? if >=26.3 {
	private final PlayerRenderState state;
	private final PlayerRenderState.ItemActivationRenderState original;

	public VanillaPop(PlayerRenderState state, float partial, SubmitNodeCollector collector, Operation<Void> vanilla) {
		this.state = state;
		original = state.itemActivation;
		this.partial = partial;
		this.collector = collector;
		this.vanilla = vanilla;
	}

	boolean isActive() {
		return original != null;
	}

	int ticks() {
		return original.ticks;
	}

	float offX() {
		return original.offX;
	}

	float offY() {
		return original.offY;
	}

	void draw(PoseStack pose) {
		vanilla.call(state, pose, partial, collector);
	}

	// Returns the size to draw the item at.
	float swapItem(ItemStack stack) {
		state.itemActivation = new PlayerRenderState.ItemActivationRenderState(stack, ticks(), offX(), offY());
		ItemStackRenderState look = state.itemActivation.itemState;
		ItemLook.load(Minecraft.getInstance(), look, stack);
		return ItemLook.size(look, stack);
	}

	void restoreItem() {
		state.itemActivation = original;
	}
	//?} else {
	/*private final ScreenEffectRendererAccessor renderer;
	private final ItemStack original;

	public VanillaPop(ScreenEffectRendererAccessor renderer, float partial, SubmitNodeCollector collector, Operation<Void> vanilla) {
		this.renderer = renderer;
		original = renderer.dyeluxe$item();
		this.partial = partial;
		this.collector = collector;
		this.vanilla = vanilla;
	}

	boolean isActive() {
		return original != null && ticks() > 0;
	}

	int ticks() {
		return renderer.dyeluxe$ticks();
	}

	float offX() {
		return renderer.dyeluxe$offX();
	}

	float offY() {
		return renderer.dyeluxe$offY();
	}

	void draw(PoseStack pose) {
		vanilla.call(pose, partial, collector);
	}

	// Returns the size to draw the item at.
	float swapItem(ItemStack stack) {
		renderer.dyeluxe$setItem(stack);
		return ItemLook.size(ItemLook.of(Minecraft.getInstance(), stack), stack);
	}

	void restoreItem() {
		renderer.dyeluxe$setItem(original);
	}
	*///?}

	float partial() {
		return partial;
	}
}
