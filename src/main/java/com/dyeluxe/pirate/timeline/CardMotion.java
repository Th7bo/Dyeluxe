package com.dyeluxe.pirate.timeline;

public final class CardMotion {
	private static final double FLY_STARTS = Keyframes.secondsAt(2);
	private static final double FLY_ENDS = Keyframes.secondsAt(96);

	private static final Keyframes FLY_HEIGHT = Keyframes.everyFrameFrom(2,
			720, 706, 688, 666, 640, 611, 579.4, 546.2, 514.5, 483.5, 454.4, 428.6, 404.1, 382.9, 363.2,
			345.7, 330, 316.4, 304.1, 293.5, 284.5, 275.9, 269.7, 263.6, 258.8, 255.3, 252.5, 250.7, 250);
	private static final Keyframes FLY_SIZE = Keyframes.everyFrameFrom(2,
			.47, .505, .54, .575, .61, .645, .68, .71, .744, .77, .795, .825, .846, .871, .891,
			.907, .922, .937, .948, .958, .968, .973, .98, .985, .988, .993, .995, .998, 1);
	private static final Keyframes FLY_OPACITY = Keyframes.everyFrameFrom(2,
			0, .04, .08, .13, .185, .25, .335, .4, .48, .58, .62, .69, .725, .765, .81,
			.84, .89, .91, .945, .965, .98, 1);
	private static final Keyframes GROWTH = Keyframes.of(
			69, 1, 70, 1.015, 75, 1.045, 80, 1.1, 83, 1.135, 85, 1.155, 88, 1.178);

	private static final Keyframes SHAKE = Keyframes.everyFrameFrom(30,
			0, 1.65, -.7, .06, 2.4, 2.14, 2.92, 3.18, 2.14, -.46, -1.76, -2.28, -1.76, 1.1, 2.66, 1.1, -1.76, -2.54,
			-3.06, -2.02, .06, 2.14, .58, -.46, .58, .32, -2.02, -.46, 1.62, -.46, -3.06, -2.02, .58, .58, -2.54,
			-3.83, -1.76, 1.62, 3.44, 5, 2.92, 1.36, 1.1, 1.88, 2.14, 1.62, .06, -1.24, -2.28, -.72, .32, .06, -.2,
			.86, 2.2, .3, -3.2, -5.1, -3);

	private static final Keyframes CHARGE = Keyframes.of(74, 0, 80, .75, 86, 1);
	private static final Keyframes BULGE = Keyframes.of(71, 0, 76, .05, 81, .15, 86, .24);

	private static final double LANDS = Keyframes.secondsAt(96);
	private static final Keyframes LANDED_SIZE = Keyframes.everyFrameFrom(96, 1.16, 1.12, 1.08, 1.05, 1.03, 1.01, 1);
	private static final Keyframes LANDED_TILT = Keyframes.everyFrameFrom(99,
			2, 1.9, 1.66, 2.1, 3.3, 4.05, 3.87, 2.6, .95, -.48, -.95, -.48, .73, 1.8, 2.5, 2.1, 2.1, 2.37,
			2.7, 3, 3.07, 2.44, 0);
	private static final Keyframes SLOW_SHRINK = Keyframes.of(
			154, 1, 160, .995, 170, .985, 178, .97, 192, .951, 204, .934, 220, .924, 240, .914, 280, .907);

	private CardMotion() {}

	public static boolean isFlying(double seconds) {
		return seconds > FLY_STARTS && seconds < FLY_ENDS;
	}

	public static double flyHeight(double seconds) {
		return FLY_HEIGHT.at(seconds);
	}

	public static double flySize(double seconds) {
		return FLY_SIZE.at(seconds) * GROWTH.at(seconds);
	}

	public static double flyOpacity(double seconds) {
		return FLY_OPACITY.at(seconds);
	}

	public static double shake(double seconds) {
		return SHAKE.at(seconds);
	}

	public static double charge(double seconds) {
		return CHARGE.at(seconds);
	}

	public static double bulge(double seconds) {
		return BULGE.at(seconds);
	}

	public static boolean hasLanded(double seconds) {
		return seconds >= LANDS;
	}

	public static double landedSize(double seconds) {
		return LANDED_SIZE.at(seconds) * SLOW_SHRINK.at(seconds);
	}

	public static double landedTilt(double seconds) {
		return LANDED_TILT.at(seconds);
	}

	static double slowShrink(double seconds) {
		return SLOW_SHRINK.at(seconds);
	}
}
