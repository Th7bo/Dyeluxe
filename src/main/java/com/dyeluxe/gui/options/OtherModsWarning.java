package com.dyeluxe.gui.options;

import com.dyeluxe.gui.draw.Painter;
import com.dyeluxe.gui.draw.TextWrap;
import com.dyeluxe.gui.layout.Pointer;
import com.dyeluxe.gui.motion.FrameClock;
import com.dyeluxe.gui.motion.SwitchMotion;
import com.dyeluxe.gui.widget.WarningBox;
import com.dyeluxe.gui.widget.WarningButton;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;
import java.util.function.BooleanSupplier;

final class OtherModsWarning {
	private static final String ADVICE = "Turn them off in those mods, or both will play at once.";
	private static final int BUTTON_RIGHT = 9;
	private static final int GAP_BESIDE_BUTTON = 8;
	private static final int GAP_ABOVE_BUTTON = 6;
	private static final int PADDING = 7;
	private static final int MOST_LINES_BESIDE_BUTTON = 3;
	private static final int NARROWEST_TEXT = 40;

	private final String problem;
	private final BooleanSupplier understood;
	private final Runnable understand;
	private final Painter draw;
	private final FrameClock clock;
	private final WarningBox box;
	private final WarningButton button;
	private final SwitchMotion motion = new SwitchMotion();

	private int room = -1;
	private int version;
	private boolean buttonBelow;
	private List<FormattedCharSequence> lines = List.of();
	private int height;

	OtherModsWarning(String mods, BooleanSupplier understood, Runnable understand,
			Painter draw, Pointer pointer, FrameClock clock) {
		problem = "Other mods (" + mods + ") have animations too.";
		this.understood = understood;
		this.understand = understand;
		this.draw = draw;
		this.clock = clock;
		box = new WarningBox(draw);
		button = new WarningButton(draw, pointer, "I understand");
	}

	boolean pending() {
		return !understood.getAsBoolean();
	}

	double follow(boolean isCurrentPage) {
		return motion.follow(pending(), isCurrentPage, clock.seconds());
	}

	int height(int left, int right) {
		int newRoom = box.textRoom(left, right);
		int newVersion = draw.window().version();
		if (newRoom != room || newVersion != version) {
			room = newRoom;
			version = newVersion;
			layOut();
		}
		return height;
	}

	private void layOut() {
		lines = wrapped(room - button.width() - draw.pixels(GAP_BESIDE_BUTTON));
		buttonBelow = lines.size() > MOST_LINES_BESIDE_BUTTON;
		if (buttonBelow) lines = wrapped(room);

		int textHeight = WarningBox.textHeight(lines.size());
		int insideHeight = buttonBelow
				? textHeight + GAP_ABOVE_BUTTON + WarningButton.HEIGHT
				: Math.max(textHeight, WarningButton.HEIGHT);
		height = draw.pixels(PADDING + insideHeight + PADDING);
	}

	private List<FormattedCharSequence> wrapped(int pixels) {
		int width = Math.max(NARROWEST_TEXT, pixels / draw.onePixel());
		boolean oneLineEach = draw.font().width(problem) <= width && draw.font().width(ADVICE) <= width;
		String between = oneLineEach ? "\n" : " ";
		return TextWrap.wrap(draw.font(), Component.literal(problem + between + ADVICE), width);
	}

	void draw(int left, int right, int top, boolean canHover, boolean isCurrentPage) {
		box.draw(left, top, right, height, lines);
		int buttonHeight = draw.pixels(WarningButton.HEIGHT);
		if (buttonBelow) {
			int buttonTop = top + height - draw.pixels(PADDING) - buttonHeight;
			button.draw(left + box.textLeft(), buttonTop, canHover && pending(), isCurrentPage);
		} else {
			int buttonLeft = right - draw.pixels(BUTTON_RIGHT) - button.width();
			button.draw(buttonLeft, top + (height - buttonHeight) / 2, canHover && pending(), isCurrentPage);
		}
	}

	boolean click() {
		if (!pending() || !button.underPointer()) return false;
		understand.run();
		return true;
	}
}
