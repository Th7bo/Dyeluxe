package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.pirate.timeline.StageMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

public final class PopupScene {
	private static final float SCREEN_HEIGHT = 1080f;

	private final WonItems items;
	private final boolean lootshared;
	private final PopupFrame frame;
	private final BrokenCards broken = new BrokenCards();
	private CardTable table;
	private TitleLayer title;
	private GhostLayer ghost;

	public PopupScene(WonItems items, boolean lootshared) {
		this.items = items;
		this.lootshared = lootshared;
		frame = new PopupFrame(items.colours(), items.pace());
		layOut();
	}

	public void layOut() {
		table = new CardTable(items);
		List<WonItem> kept = items.kept();
		title = kept.isEmpty() ? null : new TitleLayer(kept, lootshared);
		List<String> names = kept.stream().map(item -> item.subject().name()).distinct().toList();
		ghost = names.size() == 1 ? new GhostLayer(names.getFirst()) : null;
	}

	public void draw(GuiGraphicsExtractor graphics, double seconds) {
		frame.moveTo(seconds);
		table.moveTo(frame);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(graphics.guiWidth() / 2f, 0);
		float pixel = graphics.guiHeight() / SCREEN_HEIGHT;
		pose.scale(pixel, pixel);
		if (title != null || frame.sinceBreak < 0) drawStage(graphics);
		broken.draw(graphics, frame, table.breaking());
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
