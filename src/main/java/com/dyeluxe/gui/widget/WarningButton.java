package com.dyeluxe.gui.widget;

import com.dyeluxe.gui.draw.Label;
import com.dyeluxe.gui.draw.Painter;
import com.dyeluxe.gui.draw.Palette;
import com.dyeluxe.gui.layout.HitBox;
import com.dyeluxe.gui.layout.Pointer;

public final class WarningButton {
	public static final int HEIGHT = 16;
	private static final int PADDING = 8;
	private static final int CORNER = 3;

	private final Painter draw;
	private final Pointer pointer;
	private final Label text;
	private final HitBox place = new HitBox();

	public WarningButton(Painter draw, Pointer pointer, String text) {
		this.draw = draw;
		this.pointer = pointer;
		this.text = new Label(text);
	}

	public int width() {
		int textWidth = draw.width(text) - draw.onePixel();
		return textWidth + 2 * draw.pixels(PADDING);
	}

	public void draw(int left, int top, boolean canHover, boolean canClick) {
		int right = left + width();
		int bottom = top + draw.pixels(HEIGHT);
		boolean hovered = canHover && pointer.in(left, top, right, bottom);
		int background = hovered ? Palette.WARNING_BUTTON_HOVER : Palette.WARNING_BUTTON;
		draw.round(left, top, right, bottom, draw.pixels(CORNER), background);
		int textTop = top + draw.pixels((HEIGHT - Painter.TEXT_HEIGHT) / 2);
		draw.text(text, left + draw.pixels(PADDING), textTop, Palette.WARNING_BAR, true);
		if (canClick) place.set(left, top, right, bottom);
	}

	public boolean underPointer() {
		return pointer.in(place);
	}
}
