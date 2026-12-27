package com.dyeluxe.pirate.gizmo;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeArea;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.text.BigText;
import com.dyeluxe.pirate.text.WonNames;
import com.dyeluxe.pirate.timeline.GizmoMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class GizmoTitle {
	private static final BigText FOUND = BigText.plain("YOU FOUND");
	private static final int WHITE = 0xFFFFFF;
	private static final double FOUND_TOP = 264;
	private static final double FOUND_HEIGHT = 23.5;
	private static final double NAME_MIDDLE = 315.25;
	private static final double NAME_HEIGHT = 34.5;
	private static final double ROOM_BETWEEN_WINGS = 149;
	private static final double SPARE_BESIDE_NAME = 24;
	private static final double SPARE_BESIDE_SEVERAL_ROWS = 60;
	private static final double GLOW_MIDDLE = 313.5;
	private static final double SMALLEST_GLOW = 125.5;
	private static final double GLOW_ROOM = 48;

	private final WonNames names;

	GizmoTitle(List<WonItem> items) {
		names = new WonNames(items, NAME_HEIGHT);
	}

	double wingsWiderBy() {
		double spare = names.rowCount() > 1 ? SPARE_BESIDE_SEVERAL_ROWS : SPARE_BESIDE_NAME;
		return Math.max(0, names.halfWidth(NAME_HEIGHT) + spare - ROOM_BETWEEN_WINGS);
	}

	double tallerBy() {
		return names.tallerBy(NAME_HEIGHT);
	}

	void drawFound(GuiGraphicsExtractor graphics, GizmoFrame frame) {
		FOUND.draw(graphics, 0, FOUND_TOP, FOUND_HEIGHT, WHITE, opacity(frame));
	}

	void drawName(GuiGraphicsExtractor graphics, GizmoFrame frame) {
		drawGlow(graphics, frame);
		double middle = NAME_MIDDLE + tallerBy() / 2;
		names.draw(graphics, middle, NAME_HEIGHT, opacity(frame));
	}

	private static double opacity(GizmoFrame frame) {
		return frame.fade * GizmoMotion.textOpacity(frame.seconds);
	}

	private void drawGlow(GuiGraphicsExtractor graphics, GizmoFrame frame) {
		double halfWidth = Math.max(SMALLEST_GLOW, names.halfWidth(NAME_HEIGHT));
		double halfTaller = tallerBy() / 2;
		double halfHeight = GLOW_ROOM + halfTaller;
		ShapeArea area = new ShapeArea(-halfWidth - GLOW_ROOM, -halfHeight, halfWidth + GLOW_ROOM, halfHeight);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(0, (float) (GLOW_MIDDLE + halfTaller));
		ShapeBrush.draw(graphics, PopupShape.GIZMO_GLOW, frame.colours, frame.fade * GizmoMotion.glowOpacity(frame.seconds),
				ShapeDetails.nameGlow(halfWidth, halfTaller), area);
		pose.popMatrix();
	}
}
