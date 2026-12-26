package com.dyeluxe.pirate.timeline;

public final class TokenMotion {
	private static final double APPEARS = Keyframes.secondsAt(93);
	private static final Keyframes WIDTH = Keyframes.of(
			93, 150, 94, 230, 95, 320, 97, 349, 98, 346, 99, 315, 100, 292, 101, 269, 102, 240, 103, 214, 104, 205,
			105, 196, 106, 188, 107, 184, 108, 180, 110, 178, 114, 176);
	private static final Keyframes HEAT = Keyframes.of(91, 1, 100, 1, 105, .75, 112, .3, 120, 0);

	private TokenMotion() {}

	public static boolean isVisible(double seconds) {
		return seconds >= APPEARS;
	}

	public static double width(double seconds) {
		return WIDTH.at(seconds) * CardMotion.slowShrink(seconds);
	}

	public static double heat(double seconds) {
		return HEAT.at(seconds);
	}
}
