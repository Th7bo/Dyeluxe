package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeArea;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.text.BigText;
import com.dyeluxe.pirate.text.WonNames;
import com.dyeluxe.pirate.timeline.TitleMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class TitleLayer {
	private static final int GOLD = 0xFFAA00;
	private static final double FOUND_HEIGHT = 42;
	private static final double NAME_HEIGHT = 49.5;
	private static final double ROOM_BETWEEN_WINGS = 380;
	private static final double SPARE_BESIDE_LONG_NAME = 28;
	private static final double GLOW_ROOM = 190;

	private final WonNames names;
	private final BigText found;
	private final int foundColour;

	TitleLayer(List<WonItem> items, boolean lootshared) {
		names = new WonNames(items, NAME_HEIGHT);
		found = BigText.plain(lootshared ? "YOU LOOTSHARED" : "YOU FOUND");
		foundColour = lootshared ? GOLD : PopupFrame.WHITE;
	}

	double wingsWiderBy() {
		double tooWideBy = halfWidth() - ROOM_BETWEEN_WINGS;
		return tooWideBy > 0 ? tooWideBy + SPARE_BESIDE_LONG_NAME : 0;
	}

	double halfWidth() {
		return names.halfWidth(NAME_HEIGHT);
	}

	double tallerBy() {
		return names.tallerBy(NAME_HEIGHT);
	}

	void draw(GuiGraphicsExtractor graphics, PopupFrame frame) {
		drawFound(graphics, frame);
		drawName(graphics, frame);
	}

	private void drawFound(GuiGraphicsExtractor graphics, PopupFrame frame) {
		double height = FOUND_HEIGHT * TitleMotion.foundSize(frame.textTime);
		double top = TitleMotion.foundBottom(frame.textTime) - height;
		found.draw(graphics, 0, top, height, foundColour, frame.fade * TitleMotion.foundOpacity(frame.textTime));
	}

	private void drawName(GuiGraphicsExtractor graphics, PopupFrame frame) {
		double height = TitleMotion.nameHeight(frame.textTime);
		double middle = TitleMotion.nameMiddle(frame.textTime) + names.tallerBy(height) / 2;
		double opacity = frame.fade * TitleMotion.nameOpacity(frame.textTime);
		drawGlow(graphics, frame, middle, names.halfWidth(height), names.halfHeight(height), opacity / names.rowCount());
		names.draw(graphics, middle, height, opacity);
	}

	private static void drawGlow(GuiGraphicsExtractor graphics, PopupFrame frame, double middle,
			double halfWidth, double halfHeight, double opacity) {
		ShapeArea area = new ShapeArea(-halfWidth - GLOW_ROOM, -halfHeight - GLOW_ROOM,
				halfWidth + GLOW_ROOM, halfHeight + GLOW_ROOM);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(0, (float) middle);
		ShapeDetails glow = ShapeDetails.nameGlow(halfWidth, halfHeight);
		ShapeBrush.draw(graphics, PopupShape.NAME_GLOW, frame.colours, opacity, glow, area);
		pose.popMatrix();
	}
}
