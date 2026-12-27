package com.dyeluxe.pirate.text;

import com.dyeluxe.pirate.subject.WonItem;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class WonNames {
	private static final int GOLD = 0xFFAA00;
	private static final int WHITE = 0xFFFFFF;
	private static final double WIDEST_ROW = 1080;
	private static final double HIGHEST = 112;
	private static final double FROM_ROW_TO_ROW = 1.45;
	private static final double SMALLEST = .3;
	private static final double SMALLER_STEP = .05;
	private static final BigText AND = BigText.bold(" + ");

	private final double fullHeight;
	private final List<NameRow> names = new ArrayList<>();
	private List<NameRow> rows;
	private double size;

	public WonNames(List<WonItem> items, double fullHeight) {
		this.fullHeight = fullHeight;
		copiesByName(items).forEach((name, copies) -> names.add(nameRow(name, copies, colourOf(name, items))));
		size = Math.min(1, WIDEST_ROW / names.stream().mapToDouble(name -> name.width(fullHeight)).max().orElse(1));
		rows = wrapped();
		while (rows.size() > 1 && height(fullHeight) > HIGHEST && size > SMALLEST) {
			size -= SMALLER_STEP;
			rows = wrapped();
		}
	}

	private static Map<String, Integer> copiesByName(List<WonItem> items) {
		Map<String, Integer> copies = new LinkedHashMap<>();
		for (WonItem item : items) {
			String name = shown(item);
			copies.merge(name, item.isDoubled() ? 2 : 1, Integer::sum);
		}
		return copies;
	}

	private static int colourOf(String name, List<WonItem> items) {
		return items.stream().filter(item -> shown(item).equals(name)).findFirst().orElseThrow().subject().colours().name();
	}

	private static String shown(WonItem item) {
		return item.subject().name().toUpperCase(Locale.ROOT);
	}

	private static NameRow nameRow(String name, int copies, int colour) {
		NameRow row = new NameRow();
		row.add(BigText.bold(name), colour);
		if (copies > 1) row.add(BigText.bold(" x" + copies), GOLD);
		return row;
	}

	private List<NameRow> wrapped() {
		double letterHeight = fullHeight * size;
		List<NameRow> made = new ArrayList<>();
		NameRow current = new NameRow();
		for (NameRow name : names) {
			boolean fits = current.width(letterHeight) + AND.width(letterHeight) + name.width(letterHeight) <= WIDEST_ROW;
			if (!current.isEmpty() && !fits) {
				made.add(current);
				current = new NameRow();
			}
			if (!current.isEmpty()) current.add(AND, WHITE);
			current.addAll(name);
		}
		made.add(current);
		return made;
	}

	private double height(double nameHeight) {
		return (1 + (rows.size() - 1) * FROM_ROW_TO_ROW) * nameHeight * size;
	}

	public int rowCount() {
		return rows.size();
	}

	public double halfWidth(double nameHeight) {
		return rows.stream().mapToDouble(row -> row.width(nameHeight * size)).max().orElse(0) / 2;
	}

	public double tallerBy(double nameHeight) {
		return Math.max(0, height(nameHeight) - nameHeight);
	}

	public double halfHeight(double nameHeight) {
		return height(nameHeight) / 2;
	}

	public void draw(GuiGraphicsExtractor graphics, double middle, double nameHeight, double opacity) {
		double letterHeight = nameHeight * size;
		double rowMiddle = middle - height(nameHeight) / 2 + letterHeight / 2;
		for (NameRow row : rows) {
			row.draw(graphics, rowMiddle, letterHeight, opacity);
			rowMiddle += letterHeight * FROM_ROW_TO_ROW;
		}
	}
}
