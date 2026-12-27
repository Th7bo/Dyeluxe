package com.dyeluxe.rare;

import net.minecraft.network.chat.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record RareDropLine(String title, String item, boolean inBrackets) {
	private static final String TITLE = "(?<title>(?:(?:VERY |CRAZY )?RARE|INSANE) DROP!)";
	private static final String MAGIC_FIND = "(?:\\s+\\(\\+[^()]*Magic Find\\))?";
	private static final Pattern DROP = Pattern.compile(TITLE + "\\s+(?<bracket>\\(?)(?<item>.+?)\\)?" + MAGIC_FIND);
	private static final int RED = 0xFF5555;
	private static final int PINK = 0xFF55FF;
	private static final int PURPLE = 0xAA00AA;
	private static final int AQUA = 0x55FFFF;

	public static RareDropLine read(String text) {
		Matcher line = DROP.matcher(text);
		if (!line.matches()) return null;
		boolean inBrackets = !line.group("bracket").isEmpty();
		return new RareDropLine(line.group("title"), DropText.itemName(line.group("item")), inBrackets);
	}

	public DropTitle titleIn(Component message) {
		return DropTitle.colouredLike(message, "DROP!", title, usualColour());
	}

	private int usualColour() {
		if (title.startsWith("INSANE")) return RED;
		if (title.startsWith("CRAZY")) return PINK;
		return title.startsWith("VERY") ? PURPLE : AQUA;
	}
}
