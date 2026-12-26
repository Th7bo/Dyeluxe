package com.dyeluxe.pirate.timeline;

import static com.dyeluxe.render.Easing.easeOut;

public final class TitleMotion {
	private static final double FOUND_FULL_WIDTH = 262;
	private static final Keyframes FOUND_WIDTH = Keyframes.of(
			102, 189, 103, 203, 104, 217, 105, 230, 106, 243, 107, 254.5, 108, 264, 109, 275.5, 110, 285, 111, 294,
			112, 300, 113, 294, 114, 276.5, 115, 264, 116, 256.5, 117, 251, 118, 248, 119, 246, 120, 245, 136, 245,
			152, 249, 176, 256, 192, FOUND_FULL_WIDTH, 208, 267, 240, 272);
	private static final Keyframes FOUND_BOTTOM = Keyframes.of(
			102, 380, 103, 392, 104, 402, 105, 412, 106, 421, 107, 429.5, 108, 438, 109, 446, 110, 453.5, 111, 460.5,
			112, 465, 113, 460.5, 114, 446.5, 115, 437, 116, 431, 117, 427, 118, 424, 119, 422.5, 120, 421.5,
			136, 421.5, 176, 422.5, 224, 424);
	private static final Keyframes FOUND_OPACITY = Keyframes.everyFrameFrom(100,
			0, .03, .08, .17, .25, .4, .53, .68, .78, .88, .95, 1);
	private static final TimeSpan BAND_FADES_IN = new TimeSpan(Keyframes.secondsAt(100), Keyframes.secondsAt(124));

	private static final Keyframes NAME_MIDDLE = Keyframes.everyFrameFrom(118,
			421, 432, 443.75, 456, 467.75, 479, 489.25, 499.25, 508.5, 517, 522.75, 517.25, 500.25, 488, 480.5,
			475.25, 472, 470.25, 469, 468.75);
	private static final Keyframes NAME_HEIGHT = Keyframes.everyFrameFrom(118,
			36, 39.5, 42.5, 46, 48.5, 51, 53.5, 55.5, 57, 59, 60.5, 59.5, 55.5, 53, 51, 50.5, 50, 49.5);
	private static final Keyframes NAME_GROWTH = Keyframes.of(
			208, 1, 224, 1.015, 240, 1.036, 256, 1.06, 272, 1.088, 288, 1.116, 300, 1.135, 320, 1.161, 345, 1.174);
	private static final Keyframes NAME_OPACITY = Keyframes.everyFrameFrom(117,
			0, .15, .3, .44, .59, .71, .82, .91, .98, 1);

	private static final TimeSpan GHOST = new TimeSpan(Keyframes.secondsAt(96), Keyframes.secondsAt(300));
	private static final Keyframes GHOST_OPACITY = Keyframes.of(
			96, 0, 97, .05, 100, .07, 104, .16, 108, .33, 112, .42, 120, .56, 128, .72, 140, .87, 150, .94, 192, 1,
			240, 1, 250, .95, 262, .8, 270, .645, 278, .463, 286, .26, 294, .074, 300, 0);
	private static final double GHOST_SPEED = 102.2;
	private static final double GHOST_IN_MIDDLE_AT = 3.281;

	private TitleMotion() {}

	public static double foundSize(double seconds) {
		return FOUND_WIDTH.at(seconds) / FOUND_FULL_WIDTH;
	}

	public static double foundBottom(double seconds) {
		return FOUND_BOTTOM.at(seconds);
	}

	public static double foundOpacity(double seconds) {
		return FOUND_OPACITY.at(seconds);
	}

	public static double bandOpacity(double seconds) {
		return easeOut(BAND_FADES_IN.progress(seconds));
	}

	public static double nameMiddle(double seconds) {
		return NAME_MIDDLE.at(seconds);
	}

	public static double nameHeight(double seconds) {
		return NAME_HEIGHT.at(seconds) * NAME_GROWTH.at(seconds);
	}

	public static double nameOpacity(double seconds) {
		return NAME_OPACITY.at(seconds);
	}

	public static boolean hasGhost(double seconds) {
		return GHOST.contains(seconds);
	}

	public static double ghostFromMiddle(double seconds) {
		return GHOST_SPEED * (seconds - GHOST_IN_MIDDLE_AT);
	}

	public static double ghostOpacity(double seconds) {
		return GHOST_OPACITY.at(seconds);
	}
}
