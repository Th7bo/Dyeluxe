package com.dyeluxe.gui.popup;

import com.dyeluxe.gui.draw.Accent;
import com.dyeluxe.gui.draw.Label;
import com.dyeluxe.gui.draw.Painter;
import com.dyeluxe.gui.draw.Palette;
import com.dyeluxe.gui.layout.HitBox;
import com.dyeluxe.gui.layout.Pointer;
import com.dyeluxe.gui.layout.WindowLayout;
import com.dyeluxe.gui.motion.FrameClock;
import com.dyeluxe.render.Easing;

public final class PopupCard {
	private static final int WIDTH = 400;
	private static final int HEIGHT = 250;
	private static final int SCREEN_GAP = 4;
	private static final int BORDER = 1;
	private static final int CORNER = 4;
	private static final int BAR_HEIGHT = 24;
	private static final int ACCENT_LINE = 1;
	private static final int TITLE_LEFT = 11;
	private static final int TITLE_TOP = 8;
	private static final int CLOSE_SIZE = 17;
	private static final int CLOSE_GAP = 4;
	private static final int CLOSE_TEXT_LEFT = 6;
	private static final int CLOSE_TEXT_TOP = 4;
	private static final int PADDING = 10;
	private static final int LEFT_COLUMN = 205;
	private static final double MOST_OF_WIDTH = 0.55;
	private static final double OPENING_SPEED = 18;
	private static final double CLOSING_SPEED = 30;
	private static final double TOO_FAINT = 0.02;

	private final Painter draw;
	private final WindowLayout window;
	private final Pointer pointer;
	private final FrameClock clock;
	private final Accent accent;
	private final Label title;
	private final Label cross = new Label("x");
	private final HitBox card = new HitBox();
	private final HitBox close = new HitBox();
	private double shown;

	public PopupCard(Painter draw, Pointer pointer, FrameClock clock, Accent accent, String title) {
		this.draw = draw;
		this.pointer = pointer;
		this.clock = clock;
		this.accent = accent;
		this.title = new Label(title);
		window = draw.window();
	}

	public void draw(boolean canHover, Runnable inside) {
		shown += (1 - shown) * Easing.follow(clock.seconds(), OPENING_SPEED);
		drawFaded(canHover, inside);
	}

	public boolean drawClosing(Runnable inside) {
		shown -= shown * Easing.follow(clock.seconds(), CLOSING_SPEED);
		if (shown < TOO_FAINT) {
			shown = 0;
			return false;
		}
		drawFaded(false, inside);
		return true;
	}

	private void drawFaded(boolean canHover, Runnable inside) {
		draw.graphics().nextStratum();
		draw.setFade(shown);
		draw.fill(0, 0, window.screenWidth(), window.screenHeight(), Palette.POPUP_SHADE);
		place();
		drawFrame(canHover);
		inside.run();
		draw.setFade(1);
	}

	private void place() {
		int width = Math.min(draw.pixels(WIDTH), window.screenWidth() - draw.pixels(2 * SCREEN_GAP));
		int height = Math.min(draw.pixels(HEIGHT), window.screenHeight() - draw.pixels(2 * SCREEN_GAP));
		int left = (window.screenWidth() - width) / 2;
		int top = (window.screenHeight() - height) / 2;
		card.set(left, top, left + width, top + height);
	}

	private void drawFrame(boolean canHover) {
		int radius = draw.pixels(CORNER);
		int left = card.left() + BORDER;
		int top = card.top() + BORDER;
		int right = card.right() - BORDER;
		int barBottom = top + draw.pixels(BAR_HEIGHT);
		draw.framed(card.left(), card.top(), card.right(), card.bottom(), radius, Palette.BORDER, Palette.POPUP);
		draw.roundTop(left, top, right, barBottom, radius - BORDER, Palette.HEADER);
		draw.fill(left, barBottom, right, barBottom + draw.pixels(ACCENT_LINE), accent.line());
		draw.text(title, left + draw.pixels(TITLE_LEFT), top + draw.pixels(TITLE_TOP), Palette.NAME, true);

		int closeRight = right - draw.pixels(CLOSE_GAP);
		int closeTop = top + draw.pixels(CLOSE_GAP);
		int size = draw.pixels(CLOSE_SIZE);
		close.set(closeRight - size, closeTop, closeRight, closeTop + size);
		boolean hovered = canHover && pointer.in(close);
		if (hovered) draw.round(close.left(), close.top(), close.right(), close.bottom(), draw.pixels(CORNER), Palette.PILL);
		int colour = hovered ? Palette.WHITE : Palette.TAB_TEXT;
		draw.text(cross, close.left() + draw.pixels(CLOSE_TEXT_LEFT), close.top() + draw.pixels(CLOSE_TEXT_TOP), colour, true);
	}

	public boolean contains(Pointer at) {
		return at.in(card);
	}

	public boolean closeHovered() {
		return pointer.in(close);
	}

	public int left() {
		return card.left() + draw.pixels(PADDING);
	}

	public int right() {
		return card.right() - draw.pixels(PADDING);
	}

	public int top() {
		return card.top() + BORDER + draw.pixels(BAR_HEIGHT + ACCENT_LINE + PADDING);
	}

	public int bottom() {
		return card.bottom() - draw.pixels(PADDING);
	}

	public int columnRight() {
		return left() + (int) Math.min(draw.pixels(LEFT_COLUMN), (right() - left()) * MOST_OF_WIDTH);
	}

	public int secondColumnLeft() {
		return columnRight() + draw.pixels(PADDING);
	}
}
