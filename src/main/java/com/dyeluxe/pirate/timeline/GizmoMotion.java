package com.dyeluxe.pirate.timeline;

public final class GizmoMotion {
	private static final Keyframes CARD_SIZE = Keyframes.everyFrameFrom(0,
			0, .005, .025, .057, .102, .168, .243, .335, .427, .522, .614, .699, .777, .85, .912, .965, 1.01, 1.05,
			1.082, 1.109, 1.135, 1.148, 1.161, 1.17, 1.174, 1.177, 1.148, 1.069, 1.023, 1.003, 1);
	private static final Keyframes PICTURE_SIZE = Keyframes.everyFrameFrom(32,
			2, 1.99, 1.97, 1.928, 1.867, 1.776, 1.684, 1.573, 1.481, 1.382, 1.282, 1.199, 1.116, 1.058, 1, .95, .909,
			.875, .85, .834, .817, .809, .8, .8, .834, .925, .975, 1);
	private static final Keyframes PICTURE_OPACITY = Keyframes.everyFrameFrom(31, 0, .13, .27, .45, .65, .77, .87, .97, 1);
	private static final Keyframes CARD_BELOW_ITS_PLACE = Keyframes.everyFrameFrom(90,
			103, 102.5, 100, 96.5, 92, 86.5, 80.5, 74, 67.5, 61, 54.5, 48.5, 43, 37.5, 33, 28.5, 24, 20.5, 17, 14,
			11.5, 9, 7, 5.5, 4, 2.5, 1.5, 1, .5, .25, 0);
	private static final Keyframes WINGS_CLOSER_BY = Keyframes.everyFrameFrom(91,
			43.5, 42, 40, 37.5, 35.5, 33, 30, 27.5, 25, 22.5, 20, 17.5, 15.5, 13.5, 11.5, 10, 8.5, 7, 6, 4.5, 3.5, 3,
			2, 1.5, 1, .75, .5, .25, 0);
	private static final Keyframes WING_OPACITY = Keyframes.everyFrameFrom(91,
			0, .05, .13, .28, .39, .52, .61, .69, .73, .8, .84, .88, .92, .95, .97, .99, 1);
	private static final Keyframes GLOW_OPACITY = Keyframes.everyFrameFrom(93,
			0, .04, .07, .1, .15, .19, .21, .25, .3, .35, .39, .45, .5, .54, .61, .66, .68, .73, .79, .81, .865, .9,
			.93, .96, .98, 1);
	private static final Keyframes TEXT_OPACITY = Keyframes.everyFrameFrom(91,
			0, .01, .02, .06, .1, .14, .17, .21, .26, .325, .365, .43, .468, .51, .57, .616, .66, .7, .755, .79, .825,
			.86, .89, .92, .945, .965, .98, .985, .99, 1);
	public static final TimeSpan CARDS_SPREAD = new TimeSpan(Keyframes.secondsAt(90), Keyframes.secondsAt(116));
	private static final double FADE_LASTS = .3;
	private static final TimeSpan FADE_OUT = new TimeSpan(PopupClock.GIZMO.length() - FADE_LASTS, PopupClock.GIZMO.length());

	private GizmoMotion() {}

	public static double cardSize(double seconds) {
		return CARD_SIZE.at(seconds);
	}

	public static double cardBelowItsPlace(double seconds) {
		return CARD_BELOW_ITS_PLACE.at(seconds);
	}

	public static double pictureSize(double seconds) {
		return PICTURE_SIZE.at(seconds);
	}

	public static double pictureOpacity(double seconds) {
		return PICTURE_OPACITY.at(seconds);
	}

	public static double wingsCloserBy(double seconds) {
		return WINGS_CLOSER_BY.at(seconds);
	}

	public static double wingOpacity(double seconds) {
		return WING_OPACITY.at(seconds);
	}

	public static double glowOpacity(double seconds) {
		return GLOW_OPACITY.at(seconds);
	}

	public static double textOpacity(double seconds) {
		return TEXT_OPACITY.at(seconds);
	}

	public static double fade(double seconds) {
		return 1 - FADE_OUT.progress(seconds);
	}
}
