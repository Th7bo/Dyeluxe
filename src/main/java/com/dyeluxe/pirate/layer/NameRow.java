package com.dyeluxe.pirate.layer;

import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.List;

final class NameRow {
	private record Part(BigText words, int colour) {}

	private final List<Part> parts = new ArrayList<>();

	void add(BigText words, int colour) {
		parts.add(new Part(words, colour));
	}

	void addAll(NameRow other) {
		parts.addAll(other.parts);
	}

	boolean isEmpty() {
		return parts.isEmpty();
	}

	double width(double letterHeight) {
		return parts.stream().mapToDouble(part -> part.words.width(letterHeight)).sum();
	}

	void draw(GuiGraphicsExtractor graphics, double middle, double letterHeight, double opacity) {
		double left = -width(letterHeight) / 2;
		for (Part part : parts) {
			double width = part.words.width(letterHeight);
			part.words.draw(graphics, left + width / 2, middle - letterHeight / 2, letterHeight, part.colour, opacity);
			left += width;
		}
	}
}
