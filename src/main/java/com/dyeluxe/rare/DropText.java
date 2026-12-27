package com.dyeluxe.rare;

import com.dyeluxe.chat.ChatText;
import net.minecraft.network.chat.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DropText {
	private static final Pattern GAPS = Pattern.compile("[ \\t]+");
	private static final Pattern BEFORE_NAME = Pattern.compile("^(?:\\d+x\\s+)?[^A-Za-z0-9]*");
	private static final Pattern BOOK = Pattern.compile("Enchanted Book \\((.+)\\)");
	private static final Pattern PET = Pattern.compile("Lvl \\d+\\] (.+)");

	private DropText() {}

	public static String clean(Component message) {
		String plain = ChatText.plain(message);
		return ChatText.tooLong(plain) ? "" : GAPS.matcher(plain.strip()).replaceAll(" ");
	}

	public static String itemName(String shown) {
		String item = BEFORE_NAME.matcher(shown.replace('\u2019', '\'')).replaceFirst("").strip();
		Matcher book = BOOK.matcher(item);
		if (book.matches()) return book.group(1);
		Matcher pet = PET.matcher(item);
		return pet.matches() ? pet.group(1) + " Pet" : item;
	}
}
