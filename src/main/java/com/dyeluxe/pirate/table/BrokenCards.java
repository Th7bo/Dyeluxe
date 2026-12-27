package com.dyeluxe.pirate.table;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.effect.BlockBreak;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class BrokenCards {
	private static final int TICKS_PER_SECOND = 20;

	private final CardRoom room;
	private List<BlockBreak.BrokenPiece> glass;

	public BrokenCards(CardRoom room) {
		this.room = room;
	}

	public void draw(GuiGraphicsExtractor graphics, double sinceBreak, int colour, List<TableCard> cards) {
		if (cards.isEmpty() || sinceBreak < 0) return;
		if (glass == null) {
			Minecraft.getInstance().getSoundManager().play(cards.getFirst().picture().breakSound());
			shatter(cards);
		}
		double ticks = sinceBreak * TICKS_PER_SECOND;
		BlockBreak.draw(graphics, glass, ticks, null, colour, colour);
		cards.stream().map(TableCard::picture).distinct().forEach(picture -> picture.drawPieces(graphics, ticks));
	}

	private void shatter(List<TableCard> cards) {
		glass = new ArrayList<>();
		Random random = new Random();
		for (TableCard card : cards) {
			float size = (float) card.size();
			float width = (float) room.card().width() * size;
			float height = (float) room.card().height() * size;
			float left = (float) card.middleX() - width / 2;
			float top = (float) card.middleY() - height / 2;
			BlockBreak.burst(glass, left, top, width, height, width, true, random);
			breakPicture(card, size, random);
		}
	}

	private void breakPicture(TableCard card, float size, Random random) {
		try {
			card.picture().breakAt((float) card.middleX(), (float) card.middleY(), size * (float) room.card().pictureSize(), random);
		} catch (Exception error) {
			Dyeluxe.LOGGER.warn("[Dyeluxe] Could not break the picture on a deleted card", error);
		}
	}
}
