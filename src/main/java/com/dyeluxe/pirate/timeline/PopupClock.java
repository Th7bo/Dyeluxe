package com.dyeluxe.pirate.timeline;

import com.dyeluxe.effect.BlockBreak;

public record PopupClock(double length, double aura, double breaksAt, double latestHelmetResult) {
	static final double LENGTH = 9.1;
	static final PopupClock VIDEO = new PopupClock(LENGTH, 1.55, 1.95, 1.35);
	static final PopupClock JINGLE = new PopupClock(LENGTH, 1.15, 1.75, 1.0);
	static final PopupClock GIZMO = new PopupClock(6, 1.55, 2.1, 1.45);

	private static final double NAME_IS_SHOWN = 2.0;
	private static final double SCREENSHOT = 3.6;
	private static final double SCREENSHOT_BEFORE_BREAK = .06;

	public boolean isOver(double seconds, boolean deleted) {
		return seconds >= (deleted ? breaksAt + BlockBreak.LIFE : length);
	}

	public double screenshotAt(boolean deleted) {
		return deleted ? breaksAt - SCREENSHOT_BEFORE_BREAK : SCREENSHOT;
	}

	public boolean canStillChangeResult(double seconds) {
		return seconds < latestHelmetResult;
	}

	public boolean nameIsShown(double seconds) {
		return seconds >= NAME_IS_SHOWN;
	}
}
