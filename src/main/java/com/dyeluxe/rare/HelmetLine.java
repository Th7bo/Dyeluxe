package com.dyeluxe.rare;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record HelmetLine(String item, boolean doubled) {
	private static final Pattern RESULT = Pattern.compile(
			"(?:JACKPOT! You just (?<doubled>DOUBLED)|WOMP WOMP! You just DELETED) an? (?<item>.+?)(?: x[\\d,]+)?!");

	public static HelmetLine read(String text) {
		Matcher line = RESULT.matcher(text);
		return line.matches() ? new HelmetLine(DropText.itemName(line.group("item")), line.group("doubled") != null) : null;
	}
}
