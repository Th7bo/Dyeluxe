package com.dyeluxe.rare;

import com.dyeluxe.chat.ChatText;
import com.dyeluxe.chat.TextPiece;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;

public record DropTitle(String text, int colour) {
	public static DropTitle colouredLike(Component message, String titleWord, String text, int usualColour) {
		for (TextPiece piece : ChatText.styledPieces(message)) {
			if (!piece.text().contains(titleWord) || piece.colour() == null) continue;
			var colour = TextColor.parseColor(piece.colour()).result();
			if (colour.isPresent()) return new DropTitle(text, colour.get().getValue());
		}
		return new DropTitle(text, usualColour);
	}
}
