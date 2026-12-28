package com.dyeluxe.badge;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;

public final class PictureText {
	private PictureText() {}

	public static Component of(char letter, Identifier font) {
		Style style = Style.EMPTY
				.withFont(new FontDescription.Resource(font))
				.withColor(ChatFormatting.WHITE)
				.withBold(false)
				.withItalic(false)
				.withoutShadow();
		return Component.literal(String.valueOf(letter)).withStyle(style);
	}
}
