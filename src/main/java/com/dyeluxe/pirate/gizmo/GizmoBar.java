package com.dyeluxe.pirate.gizmo;

import com.dyeluxe.pirate.shape.BlackBar;
import com.dyeluxe.pirate.timeline.GizmoMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class GizmoBar {
	private static final double MIDDLE_Y = 298;
	private static final double HALF_HEIGHT = 62;
	private static final double ROOM_BESIDE_WINGS = 110;

	private GizmoBar() {}

	static void draw(GuiGraphicsExtractor graphics, GizmoFrame frame, GizmoTitle title) {
		double halfTaller = title.tallerBy() / 2;
		double halfWidth = GizmoWings.fromMiddle(frame, title) + ROOM_BESIDE_WINGS;
		double opacity = frame.fade * GizmoMotion.wingOpacity(frame.seconds);
		BlackBar.draw(graphics, frame.colours, MIDDLE_Y + halfTaller, halfWidth, HALF_HEIGHT + halfTaller, opacity);
	}
}
