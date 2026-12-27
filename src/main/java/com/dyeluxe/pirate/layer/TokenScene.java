package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.PopupScene;
import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.pirate.table.BrokenCards;
import com.dyeluxe.pirate.table.CardRoom;
import com.dyeluxe.pirate.table.CardTable;
import com.dyeluxe.pirate.timeline.StageMotion;
import com.dyeluxe.pirate.timeline.TimeSpan;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

public final class TokenScene implements PopupScene {
	private static final float SCREEN_HEIGHT = 1080f;
	private static final TimeSpan CARDS_SPREAD = new TimeSpan(1.40, 1.53);
	private static final double CARD_WIDTH = 180;
	private static final double CARD_HEIGHT = 170;
	private static final double PICTURE_SIZE = 1;
	private static final double FROM_CARD_TO_CARD = 280;
	private static final double FROM_ROW_TO_ROW = 230;
	private static final double WIDEST = 1700;
	private static final double HIGHEST = 325;
	private static final CardRoom.Card CARD = new CardRoom.Card(CARD_WIDTH, CARD_HEIGHT, PICTURE_SIZE);
	private static final CardRoom.Spacing SPACING = new CardRoom.Spacing(FROM_CARD_TO_CARD, FROM_ROW_TO_ROW);
	private static final CardRoom CARD_ROOM = new CardRoom(PopupFrame.CARD_Y, CARD, SPACING, new CardRoom.Limit(WIDEST, HIGHEST));

	private final WonItems items;
	private final boolean lootshared;
	private final PopupFrame frame;
	private final BrokenCards broken = new BrokenCards(CARD_ROOM);
	private CardTable table;
	private TitleLayer title;
	private GhostLayer ghost;

	public TokenScene(WonItems items, boolean lootshared) {
		this.items = items;
		this.lootshared = lootshared;
		frame = new PopupFrame(items.colours(), items.pace());
		layOut();
	}

	@Override
	public void layOut() {
		table = new CardTable(items, CARD_ROOM, CARDS_SPREAD);
		List<WonItem> kept = items.kept();
		title = kept.isEmpty() ? null : new TitleLayer(kept, lootshared);
		List<String> names = kept.stream().map(item -> item.subject().name()).distinct().toList();
		ghost = names.size() == 1 ? new GhostLayer(names.getFirst()) : null;
	}

	@Override
	public void draw(GuiGraphicsExtractor graphics, double seconds) {
		frame.moveTo(seconds);
		table.moveTo(frame.seconds, frame.sinceBreak);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(graphics.guiWidth() / 2f, 0);
		float pixel = graphics.guiHeight() / SCREEN_HEIGHT;
		pose.scale(pixel, pixel);
		if (title != null || frame.sinceBreak < 0) drawStage(graphics);
		broken.draw(graphics, frame.sinceBreak, items.colours().main(), table.breaking());
		pose.popMatrix();
	}

	private void drawStage(GuiGraphicsExtractor graphics) {
		Matrix3x2fStack pose = graphics.pose();
		float size = (float) StageMotion.size(frame.seconds);
		pose.translate(0, (float) StageMotion.top(frame.seconds));
		pose.scale(size, size);
		RayLayer.draw(graphics, frame);
		if (title != null) {
			BandLayer.draw(graphics, frame, title);
			if (ghost != null) ghost.draw(graphics, frame);
			WingLayer.draw(graphics, frame, title);
		}
		CardLayer.draw(graphics, frame, table.shown());
		TokenLayer.draw(graphics, frame, table.shown());
		ImpactLayer.draw(graphics, frame, table.shown());
		if (title != null) {
			title.draw(graphics, frame);
			ConfettiLayer.draw(graphics, frame);
		}
	}
}
