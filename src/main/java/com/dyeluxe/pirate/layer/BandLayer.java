package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.timeline.TitleMotion;
import com.dyeluxe.pirate.timeline.WingMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

final class BandLayer {
	private static final int MIDDLE_Y = 438;
	private static final int ROOM_BESIDE_NAME = 130;
	private static final int ROOM_BESIDE_WINGS = 240;
	private static final int HALF_HEIGHT = 100;
	private static final double DARKNESS = .5;

	private BandLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame, TitleLayer title) {
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		float halfTaller = (float) title.tallerBy() / 2;
		pose.translate(0, MIDDLE_Y + halfTaller);
		pose.scale((float) halfWidth(frame, title), HALF_HEIGHT + halfTaller);
		double opacity = frame.fade * DARKNESS * TitleMotion.bandOpacity(frame.textTime);
		ShapeBrush.draw(graphics, PopupShape.BAND, frame.colours, opacity);
		pose.popMatrix();
	}

	private static double halfWidth(PopupFrame frame, TitleLayer title) {
		double behindName = title.halfWidth() + ROOM_BESIDE_NAME;
		if (!WingMotion.isVisible(frame.wingTime)) return behindName;
		double wingTip = WingMotion.tipFromMiddle(frame.wingTime) + title.wingsWiderBy();
		return Math.max(behindName, wingTip + ROOM_BESIDE_WINGS * WingMotion.size(frame.wingTime));
	}
}
