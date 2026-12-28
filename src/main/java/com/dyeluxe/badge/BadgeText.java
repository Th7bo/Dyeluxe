package com.dyeluxe.badge;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.StringDecomposer;

import java.util.ArrayList;
import java.util.List;

final class BadgeText {
	private record Letter(int character, Style style) {}

	private BadgeText() {}

	static Component afterName(Component shown, String name, Component badge) {
		if (!shown.getString().contains(name)) return shown;
		List<Letter> letters = lettersOf(shown);
		StringBuilder plain = new StringBuilder();
		for (Letter letter : letters) plain.appendCodePoint(letter.character);
		int end = endOfName(plain.toString(), name);
		if (end < 0) return shown;
		int lettersBefore = plain.codePointCount(0, end);
		return Component.empty()
				.append(join(letters.subList(0, lettersBefore)))
				.append(" ")
				.append(badge)
				.append(join(letters.subList(lettersBefore, letters.size())));
	}

	static Component atEnd(Component shown, Component badge) {
		return Component.empty().append(shown).append(" ").append(badge);
	}

	private static List<Letter> lettersOf(Component shown) {
		List<Letter> letters = new ArrayList<>();
		StringDecomposer.iterateFormatted(shown, Style.EMPTY, (index, style, character) -> letters.add(new Letter(character, style)));
		return letters;
	}

	private static MutableComponent join(List<Letter> letters) {
		MutableComponent joined = Component.empty();
		StringBuilder run = new StringBuilder();
		Style style = Style.EMPTY;
		for (Letter letter : letters) {
			if (!letter.style.equals(style)) {
				addRun(joined, run, style);
				style = letter.style;
			}
			run.appendCodePoint(letter.character);
		}
		addRun(joined, run, style);
		return joined;
	}

	private static void addRun(MutableComponent joined, StringBuilder run, Style style) {
		if (run.isEmpty()) return;
		joined.append(Component.literal(run.toString()).withStyle(style));
		run.setLength(0);
	}

	private static int endOfName(String text, String name) {
		for (int start = text.indexOf(name); start >= 0; start = text.indexOf(name, start + 1)) {
			int end = start + name.length();
			boolean startsHere = start == 0 || !isNameLetter(text.charAt(start - 1));
			boolean endsHere = end == text.length() || !isNameLetter(text.charAt(end));
			if (startsHere && endsHere) return end;
		}
		return -1;
	}

	private static boolean isNameLetter(char letter) {
		return letter == '_' || Character.isLetterOrDigit(letter);
	}
}
