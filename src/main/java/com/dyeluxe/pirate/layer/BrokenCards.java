package com.dyeluxe.pirate.layer;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.effect.BlockBreak;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

final class BrokenCards {
	private static final float CARD_WIDTH = 180;
	private static final float CARD_HEIGHT = 170;
	private static final int TICKS_PER_SECOND = 20;

	private List<BlockBreak.BrokenPiece> glass;

	void draw(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		if (cards.isEmpty() || frame.sinceBreak < 0) return;
		if (glass == null) {
			Minecraft.getInstance().getSoundManager().play(cards.getFirst().picture.breakSound());
			shatter(cards);
		}
		double ticks = frame.sinceBreak * TICKS_PER_SECOND;
		int colour = frame.colours.main();
		BlockBreak.draw(graphics, glass, ticks, null, colour, colour);
		cards.stream().map(card -> card.picture).distinct().forEach(picture -> picture.drawPieces(graphics, ticks));
	}

	private void shatter(List<TableCard> cards) {
		glass = new ArrayList<>();
		Random random = new Random();
		for (TableCard card : cards) {
			float size = (float) card.size;
			float width = CARD_WIDTH * size;
			float height = CARD_HEIGHT * size;
			float left = (float) card.middleX - width / 2;
			float top = (float) card.middleY - height / 2;
			BlockBreak.burst(glass, left, top, width, height, width, true, random);
			breakPicture(card, size, random);
		}
	}

	private static void breakPicture(TableCard card, float size, Random random) {
		try {
			card.picture.breakAt((float) card.middleX, (float) card.middleY, size, random);
		} catch (Exception error) {
			Dyeluxe.LOGGER.warn("[Dyeluxe] Could not break the picture on a deleted card", error);
		}
	}
}
