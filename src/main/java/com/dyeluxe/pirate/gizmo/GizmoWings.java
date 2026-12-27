package com.dyeluxe.pirate.gizmo;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.timeline.GizmoMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

final class GizmoWings {
	private static final double TIP_FROM_MIDDLE = 151.3;
	private static final double MIDDLE_X = .8;
	private static final double TIP_Y = 370;
	private static final float SIZE = .679f;

	private GizmoWings() {}

	static void draw(GuiGraphicsExtractor graphics, GizmoFrame frame, GizmoTitle title) {
		double opacity = frame.fade * GizmoMotion.wingOpacity(frame.seconds);
		double fromMiddle = fromMiddle(frame, title);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		moveTo(pose, MIDDLE_X - fromMiddle);
		ShapeBrush.draw(graphics, PopupShape.GIZMO_WING, frame.colours, opacity);
		pose.popMatrix();
		pose.pushMatrix();
		moveTo(pose, MIDDLE_X + fromMiddle);
		ShapeBrush.drawMirrored(graphics, PopupShape.GIZMO_WING, frame.colours, opacity, ShapeDetails.NONE);
		pose.popMatrix();
	}

	static double fromMiddle(GizmoFrame frame, GizmoTitle title) {
		return TIP_FROM_MIDDLE - GizmoMotion.wingsCloserBy(frame.seconds) + title.wingsWiderBy();
	}

	private static void moveTo(Matrix3x2fStack pose, double tipX) {
		pose.translate((float) tipX, (float) TIP_Y);
		pose.scale(SIZE, SIZE);
	}
}
