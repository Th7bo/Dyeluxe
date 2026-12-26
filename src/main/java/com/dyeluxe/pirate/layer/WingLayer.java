package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.timeline.WingMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

final class WingLayer {
	private WingLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame, TitleLayer title) {
		if (!WingMotion.isVisible(frame.wingTime)) return;
		double fromMiddle = WingMotion.tipFromMiddle(frame.wingTime) + title.wingsWiderBy();
		drawSide(graphics, frame, PopupFrame.LEFT, fromMiddle);
		drawSide(graphics, frame, PopupFrame.RIGHT, fromMiddle);
	}

	private static void drawSide(GuiGraphicsExtractor graphics, PopupFrame frame, int side, double fromMiddle) {
		double time = frame.wingTime;
		float size = (float) WingMotion.size(time);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate((float) (side * fromMiddle), (float) WingMotion.tipHeight(time));
		pose.scale(size, size);
		pose.pushMatrix();
		pose.translate((float) (-side * WingMotion.trailCloserBy(time)), 0);
		drawShape(graphics, frame, side, PopupShape.WING_BLOCK, 1, ShapeDetails.NONE);
		drawShape(graphics, frame, side, PopupShape.WING_STREAK, WingMotion.streakOpacity(time),
				ShapeDetails.streak(WingMotion.streakLength(time)));
		pose.popMatrix();
		drawShape(graphics, frame, side, PopupShape.WING, 1, ShapeDetails.NONE);
		pose.popMatrix();
	}

	private static void drawShape(GuiGraphicsExtractor graphics, PopupFrame frame, int side, PopupShape shape,
			double opacity, ShapeDetails details) {
		double shown = frame.fade * opacity;
		if (side == PopupFrame.LEFT) ShapeBrush.draw(graphics, shape, frame.colours, shown, details);
		else ShapeBrush.drawMirrored(graphics, shape, frame.colours, shown, details);
	}
}
