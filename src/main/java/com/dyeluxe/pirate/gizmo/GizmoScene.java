package com.dyeluxe.pirate.gizmo;

import com.dyeluxe.pirate.PopupScene;
import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.pirate.table.BrokenCards;
import com.dyeluxe.pirate.table.CardTable;
import com.dyeluxe.pirate.timeline.GizmoMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

public final class GizmoScene implements PopupScene {
	private static final float SCREEN_HEIGHT = 1080f;

	private final WonItems items;
	private final GizmoFrame frame;
	private final BrokenCards broken = new BrokenCards(GizmoCards.ROOM);
	private CardTable table;
	private GizmoTitle title;

	public GizmoScene(WonItems items) {
		this.items = items;
		frame = new GizmoFrame(items.colours());
		layOut();
	}

	@Override
	public void layOut() {
		table = new CardTable(items, GizmoCards.ROOM, GizmoMotion.CARDS_SPREAD);
		List<WonItem> kept = items.kept();
		title = kept.isEmpty() ? null : new GizmoTitle(kept);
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
		if (title != null) drawFound(graphics);
		else if (frame.sinceBreak < 0) drawEmptyHanded(graphics);
		broken.draw(graphics, frame.sinceBreak, PopupColours.TOKEN_GOLD.main(), table.breaking());
		pose.popMatrix();
	}

	private void drawFound(GuiGraphicsExtractor graphics) {
		GizmoBar.draw(graphics, frame, title);
		GizmoWings.draw(graphics, frame, title);
		title.drawName(graphics, frame);
		GizmoCards.drawCards(graphics, frame, table.shown());
		title.drawFound(graphics, frame);
		GizmoCards.drawPictures(graphics, frame, table.shown());
	}

	private void drawEmptyHanded(GuiGraphicsExtractor graphics) {
		GizmoCards.drawCards(graphics, frame, table.shown());
		GizmoCards.drawPictures(graphics, frame, table.shown());
	}
}
