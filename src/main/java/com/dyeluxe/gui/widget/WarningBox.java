package com.dyeluxe.gui.widget;

import com.dyeluxe.gui.draw.Label;
import com.dyeluxe.gui.draw.Painter;
import com.dyeluxe.gui.draw.Palette;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;

public final class WarningBox {
	private static final int TEXT_LINE = 11;
	private static final int GAP_IN_TEXT_LINE = 3;
	private static final int BAR_WIDTH = 2;
	private static final int SIDE_PADDING = 9;
	private static final int TOP_PADDING = 7;
	private static final int GAP_AFTER_MARK = 7;
	private static final int CORNER_RADIUS = 3;

	private final Painter draw;
	private final Label mark = new Label("!");

	public WarningBox(Painter draw) {
		this.draw = draw;
	}

	public static int textHeight(int lines) {
		return lines * TEXT_LINE - GAP_IN_TEXT_LINE;
	}

	public int textLeft() {
		return draw.pixels(BAR_WIDTH + SIDE_PADDING + GAP_AFTER_MARK) + draw.width(mark);
	}

	public int textRoom(int left, int right) {
		return right - left - textLeft() - draw.pixels(SIDE_PADDING);
	}

	public void draw(int left, int top, int right, int height, List<FormattedCharSequence> lines) {
		int bottom = top + height;
		int barRight = left + draw.pixels(BAR_WIDTH);
		int radius = draw.pixels(CORNER_RADIUS);
		int line = draw.line();
		draw.roundSlice(left, top, right, bottom, radius, left, barRight, Palette.WARNING_BAR);
		draw.roundSlice(left, top, right, bottom, radius, barRight, right, Palette.WARNING_EDGE);
		draw.roundSlice(left + line, top + line, right - line, bottom - line, radius - line, barRight, right - line, Palette.WARNING);

		int textTop = top + draw.pixels(TOP_PADDING);
		draw.text(mark, barRight + draw.pixels(SIDE_PADDING), textTop, Palette.WARNING_BAR, true);
		for (int row = 0; row < lines.size(); row++) {
			draw.text(lines.get(row), left + textLeft(), textTop + row * draw.pixels(TEXT_LINE), Palette.NAME, true);
		}
	}
}
