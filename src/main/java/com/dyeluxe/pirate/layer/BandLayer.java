package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.BlackBar;
import com.dyeluxe.pirate.timeline.TitleMotion;
import com.dyeluxe.pirate.timeline.WingMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class BandLayer {
	private static final int MIDDLE_Y = 438;
	private static final int ROOM_BESIDE_NAME = 130;
	private static final int ROOM_BESIDE_WINGS = 240;
	private static final int HALF_HEIGHT = 100;

	private BandLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame, TitleLayer title) {
		double halfTaller = title.tallerBy() / 2;
		double opacity = frame.fade * TitleMotion.bandOpacity(frame.textTime);
		BlackBar.draw(graphics, frame.colours, MIDDLE_Y + halfTaller, halfWidth(frame, title), HALF_HEIGHT + halfTaller, opacity);
	}

	private static double halfWidth(PopupFrame frame, TitleLayer title) {
		double behindName = title.halfWidth() + ROOM_BESIDE_NAME;
		if (!WingMotion.isVisible(frame.wingTime)) return behindName;
		double wingTip = WingMotion.tipFromMiddle(frame.wingTime) + title.wingsWiderBy();
		return Math.max(behindName, wingTip + ROOM_BESIDE_WINGS * WingMotion.size(frame.wingTime));
	}
}
