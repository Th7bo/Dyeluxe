package com.dyeluxe.rare;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;

public interface RareDrop {
	int NO_RARITY_COLOUR = 0xFFFFFF;

	String name();

	String label();

	default String shortLabel() {
		return label();
	}

	default boolean usesSpriteGizmo() {
		return false;
	}

	ChatFormatting colour();

	default int rarityColour() {
		TextColor rarity = TextColor.fromLegacyFormat(colour());
		return rarity == null ? NO_RARITY_COLOUR : rarity.getValue();
	}

	ItemStack stack();
}
