package com.dyeluxe.pirate.timeline;

public final class WingMotion {
	private static final int LEFT_TIP_X = 1;
	private static final int TIP_Y = 2;
	private static final int SIZE = 3;
	private static final double VIDEO_MIDDLE = 960;

	private static final double[][] PATH = {
			{104, 878, 310, .2}, {105, 862.5, 326, .24}, {106, 845.5, 340.5, .295}, {107, 829, 357, .348},
			{108, 810.5, 375.5, .404}, {109, 790.5, 393.5, .46}, {110, 768.5, 411, .508}, {111, 747.5, 430, .564},
			{112, 727, 449, .62}, {113, 705.5, 467.5, .676}, {114, 687, 484.5, .716}, {115, 666.5, 500, .764},
			{116, 649, 514, .812}, {117, 633.5, 525.5, .836}, {118, 620, 535.5, .868}, {119, 609.5, 543, .884},
			{120, 599.5, 547.5, .9}, {121, 591, 550.5, .908}, {123, 580.5, 552, .916}, {125, 571.5, 553.5, .924},
			{131, 549, 552.5, .924}, {137, 542.5, 553, .932}, {150, 539, 553, .94}, {176, 526.5, 553.5, .964},
			{192, 517.9, 556, .996}, {224, 493.5, 554, 1.036}, {256, 471.5, 556, 1.092}, {300, 447.5, 557, 1.148},
			{360, 442.5, 557, 1.153}};
	private static final Keyframes TIP_FROM_LEFT = Keyframes.column(PATH, LEFT_TIP_X);
	private static final Keyframes TIP_HEIGHT = Keyframes.column(PATH, TIP_Y);
	private static final Keyframes WING_SIZE = Keyframes.column(PATH, SIZE);

	private static final double APPEARS = Keyframes.secondsAt(104);
	private static final Keyframes TRAIL_CLOSER_BY = Keyframes.of(107, 20, 112, 16, 117, 11, 121, 6.5, 125, 4, 131, 0);
	private static final Keyframes STREAK_LENGTH = Keyframes.of(
			124, .28, 125, .335, 126, .375, 127, .42, 128, .46, 129, .515, 130, .56, 131, .61, 132, .66,
			134, .78, 137, .88, 141, .93, 146, .98, 152, 1);
	private static final Keyframes STREAK_OPACITY = Keyframes.everyFrameFrom(122, 0, .05, .5, .6, .85, .92, 1);

	private WingMotion() {}

	public static boolean isVisible(double seconds) {
		return seconds >= APPEARS;
	}

	public static double tipFromMiddle(double seconds) {
		return VIDEO_MIDDLE - TIP_FROM_LEFT.at(seconds);
	}

	public static double tipHeight(double seconds) {
		return TIP_HEIGHT.at(seconds);
	}

	public static double size(double seconds) {
		return WING_SIZE.at(seconds);
	}

	public static double trailCloserBy(double seconds) {
		return TRAIL_CLOSER_BY.at(seconds);
	}

	public static double streakLength(double seconds) {
		return STREAK_LENGTH.at(seconds);
	}

	public static double streakOpacity(double seconds) {
		return STREAK_OPACITY.at(seconds);
	}
}
