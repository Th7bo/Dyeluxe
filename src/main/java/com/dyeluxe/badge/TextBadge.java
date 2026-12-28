package com.dyeluxe.badge;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

import java.util.regex.Pattern;

record TextBadge(Component shown) implements Badge {
	record Look(boolean bold, boolean italic, boolean underline, boolean strikethrough) {}

	private static final int LONGEST = 24;
	private static final char OLD_COLOUR_SIGN = '\u00A7';
	private static final Pattern COLOUR = Pattern.compile("#[0-9a-fA-F]{6}");
	private static final int HEXADECIMAL = 16;

	static TextBadge of(String text, String colour, Look look) {
		if (!isGood(text) || !COLOUR.matcher(colour).matches()) return null;
		Style style = Style.EMPTY
				.withColor(Integer.parseInt(colour.substring(1), HEXADECIMAL))
				.withBold(look.bold)
				.withItalic(look.italic)
				.withUnderlined(look.underline)
				.withStrikethrough(look.strikethrough);
		return new TextBadge(Component.literal(text).withStyle(style));
	}

	private static boolean isGood(String text) {
		if (text.isBlank() || text.codePointCount(0, text.length()) > LONGEST) return false;
		return text.codePoints().noneMatch(TextBadge::spoilsTheName);
	}

	private static boolean spoilsTheName(int character) {
		int kind = Character.getType(character);
		return character == OLD_COLOUR_SIGN || Character.isISOControl(character) || kind == Character.FORMAT
				|| kind == Character.LINE_SEPARATOR || kind == Character.PARAGRAPH_SEPARATOR;
	}
}
