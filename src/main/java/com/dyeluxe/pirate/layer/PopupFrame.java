package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.timeline.PopupPace;
import com.dyeluxe.pirate.timeline.StageMotion;

final class PopupFrame {
	static final int WHITE = 0xFFFFFF;
	static final double CARD_Y = 250;
	static final int LEFT = -1;
	static final int RIGHT = 1;

	final PopupColours colours;
	private final PopupPace pace;
	double seconds;
	double textTime;
	double wingTime;
	double ghostTime;
	double sinceBreak;
	double kickTilt;
	double kickSize;
	double fade;

	PopupFrame(PopupColours colours, PopupPace pace) {
		this.pace = pace;
		this.colours = colours;
	}

	void moveTo(double shownFor) {
		seconds = pace.cardTime(shownFor);
		textTime = pace.textTime(shownFor);
		wingTime = pace.wingTime(shownFor);
		ghostTime = pace.ghostTime(shownFor);
		sinceBreak = shownFor - pace.clock().breaksAt();
		kickTilt = pace.kicks().tilt(shownFor);
		kickSize = pace.kicks().size(shownFor);
		fade = StageMotion.fade(seconds);
	}
}
