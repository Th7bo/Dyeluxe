package com.dyeluxe.pirate.timeline;

final class LeavingBeats {
	static final Beat STAGE_SHRINKS = new Beat(4.2, 5.017);
	static final Beat STAGE_IS_SMALL = new Beat(5.2, 6);
	static final Beat FADES_OUT = new Beat(8.8, StageMotion.FADE_STARTS);
	static final Beat OVER = new Beat(PopupClock.LENGTH, StageMotion.FADE_ENDS);

	private LeavingBeats() {}
}
