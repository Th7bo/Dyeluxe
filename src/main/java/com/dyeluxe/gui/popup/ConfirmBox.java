package com.dyeluxe.gui.popup;

import com.dyeluxe.gui.draw.Painter;
import com.dyeluxe.gui.draw.Palette;
import com.dyeluxe.gui.draw.WrappedText;
import com.dyeluxe.gui.layout.HitBox;
import com.dyeluxe.gui.layout.Pointer;
import com.dyeluxe.gui.layout.WindowLayout;
import com.dyeluxe.gui.motion.FrameClock;
import com.dyeluxe.gui.widget.WarningBox;
import com.dyeluxe.gui.widget.WarningButton;
import com.dyeluxe.render.Easing;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;

public final class ConfirmBox implements Popup {
	private static final int WIDTH = 240;
	private static final int SCREEN_GAP = 4;
	private static final int PADDING = 7;
	private static final int GAP_ABOVE_BUTTONS = 8;
	private static final int GAP_BETWEEN_BUTTONS = 5;
	private static final double OPENING_SPEED = 18;
	private static final double CLOSING_SPEED = 30;
	private static final double TOO_FAINT = 0.02;

	private final Painter draw;
	private final FrameClock clock;
	private final OpenPopup openPopup;
	private final Component question;
	private final Runnable confirmed;
	private final WarningBox box;
	private final WarningButton confirm;
	private final WarningButton cancel;
	private final WrappedText text = new WrappedText();
	private final HitBox card = new HitBox();
	private double shown;

	public ConfirmBox(Painter draw, Pointer pointer, FrameClock clock, OpenPopup openPopup,
			String question, String confirm, String cancel, Runnable confirmed) {
		this.draw = draw;
		this.clock = clock;
		this.openPopup = openPopup;
		this.question = Component.literal(question);
		this.confirmed = confirmed;
		box = new WarningBox(draw);
		this.confirm = new WarningButton(draw, pointer, confirm);
		this.cancel = new WarningButton(draw, pointer, cancel);
	}

	public void ask() {
		openPopup.open(this);
	}

	@Override
	public boolean contains(Pointer at) {
		return at.in(card);
	}

	@Override
	public void draw() {
		shown += (1 - shown) * Easing.follow(clock.seconds(), OPENING_SPEED);
		drawFaded(true);
	}

	@Override
	public boolean drawClosing() {
		shown -= shown * Easing.follow(clock.seconds(), CLOSING_SPEED);
		if (shown < TOO_FAINT) {
			shown = 0;
			return false;
		}
		drawFaded(false);
		return true;
	}

	private void drawFaded(boolean open) {
		WindowLayout window = draw.window();
		draw.graphics().nextStratum();
		draw.setFade(shown);
		draw.fill(0, 0, window.screenWidth(), window.screenHeight(), Palette.POPUP_SHADE);
		drawBox(window, open);
		draw.setFade(1);
	}

	private void drawBox(WindowLayout window, boolean open) {
		int width = Math.min(draw.pixels(WIDTH), window.screenWidth() - draw.pixels(2 * SCREEN_GAP));
		int left = (window.screenWidth() - width) / 2;
		int right = left + width;
		List<FormattedCharSequence> lines = text.lines(draw, question, box.textRoom(left, right) / draw.onePixel());
		int height = draw.pixels(PADDING + WarningBox.textHeight(lines.size()) + GAP_ABOVE_BUTTONS + WarningButton.HEIGHT + PADDING);
		int top = (window.screenHeight() - height) / 2;
		card.set(left, top, right, top + height);
		box.draw(left, top, right, height, lines);

		int buttonTop = top + height - draw.pixels(PADDING + WarningButton.HEIGHT);
		int cancelLeft = left + box.textLeft();
		int confirmLeft = cancelLeft + cancel.width() + draw.pixels(GAP_BETWEEN_BUTTONS);
		cancel.draw(cancelLeft, buttonTop, open, open);
		confirm.draw(confirmLeft, buttonTop, open, open);
	}

	@Override
	public void click(boolean select) {
		if (confirm.underPointer()) {
			confirmed.run();
			openPopup.close();
		} else if (cancel.underPointer()) {
			openPopup.close();
		}
	}

	@Override
	public boolean scroll(double amount) {
		return true;
	}

	@Override
	public void keyPressed(KeyEvent event) {
		if (event.isEscape()) openPopup.close();
	}
}
