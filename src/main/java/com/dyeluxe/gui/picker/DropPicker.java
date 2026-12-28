package com.dyeluxe.gui.picker;

import com.dyeluxe.gui.draw.Accent;
import com.dyeluxe.gui.draw.Painter;
import com.dyeluxe.gui.layout.Pointer;
import com.dyeluxe.gui.motion.FrameClock;
import com.dyeluxe.gui.popup.OpenPopup;
import com.dyeluxe.gui.popup.Popup;
import com.dyeluxe.gui.popup.PopupCard;
import net.minecraft.client.input.KeyEvent;

public final class DropPicker implements Popup {
	private static final int GAP = 7;

	private final Painter draw;
	private final OpenPopup openPopup;
	private final PopupCard card;
	private final BossDropdown bosses;
	private final DropList drops;
	private final BossView view;

	public DropPicker(Painter draw, Pointer pointer, FrameClock clock, Accent accent, OpenPopup openPopup) {
		this.draw = draw;
		this.openPopup = openPopup;
		card = new PopupCard(draw, pointer, clock, accent, "Animated Drops");
		bosses = new BossDropdown(draw, pointer, accent);
		drops = new DropList(draw, pointer, clock, accent);
		view = new BossView(draw, pointer, clock);
	}

	public void open() {
		bosses.close();
		drops.restart();
		view.restart();
		openPopup.open(this);
	}

	@Override
	public boolean contains(Pointer at) {
		return bosses.open() || card.contains(at);
	}

	@Override
	public void draw() {
		card.draw(!bosses.open(), this::drawInside);
	}

	@Override
	public boolean drawClosing() {
		return card.drawClosing(this::drawInside);
	}

	private void drawInside() {
		view.draw(bosses.chosen(), card.secondColumnLeft(), card.top(), card.right(), card.bottom());
		int dropsTop = card.top() + draw.pixels(BossDropdown.HEIGHT + GAP);
		drops.draw(bosses.chosen(), card.left(), dropsTop, card.columnRight(), card.bottom(), !bosses.open());
		bosses.drawButton(card.left(), card.top(), card.columnRight());
		bosses.drawMenu();
	}

	@Override
	public void click(boolean select) {
		if (bosses.open()) {
			if (!bosses.clickButton()) bosses.clickMenu();
		} else if (card.closeHovered()) {
			openPopup.close();
		} else if (!bosses.clickButton()) {
			drops.click();
		}
	}

	@Override
	public boolean scroll(double amount) {
		if (!bosses.open()) drops.scroll(amount);
		return true;
	}

	@Override
	public void keyPressed(KeyEvent event) {
		if (!event.isEscape()) return;
		if (bosses.open()) bosses.close();
		else openPopup.close();
	}
}
