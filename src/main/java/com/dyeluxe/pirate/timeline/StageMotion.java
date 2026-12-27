package com.dyeluxe.pirate.timeline;

public final class StageMotion {
	private static final Keyframes SHRUNK = Keyframes.of(
			302, 0, 306, .023, 308, .055, 310, .096, 312, .151, 314, .225, 316, .307, 318, .394, 320, .475, 324, .615,
			328, .723, 332, .804, 336, .865, 340, .912, 345, .95, 350, .977, 360, 1);
	private static final double SMALLER_BY = .4;
	private static final double LOWER_BY = 39.4;
	private static final double CARD_LARGER_BY = .311;

	private static final TimeSpan RAYS = new TimeSpan(Keyframes.secondsAt(97), Keyframes.secondsAt(300));
	private static final Keyframes RAY_STRENGTH = Keyframes.of(
			97, 0, 100, .18, 102, .29, 104, .395, 105, .449, 106, .502, 107, .554, 108, .598, 109, .652, 110, .696,
			111, .74, 112, .779, 113, .823, 114, .854, 115, .897, 116, .917, 117, .943, 118, .975, 122, 1,
			272, 1, 274, .983, 276, .93, 278, .874, 280, .795, 282, .709, 284, .61, 286, .51, 288, .405, 290, .305,
			292, .207, 294, .129, 296, .066, 298, .026, 300, 0);
	private static final double RAY_DEGREES_PER_SECOND = 20;
	private static final double RAYS_UPRIGHT_AT = Keyframes.secondsAt(192);

	static final double FADE_STARTS = 10;
	static final double FADE_ENDS = 10.3;
	private static final TimeSpan FADE_OUT = new TimeSpan(FADE_STARTS, FADE_ENDS);

	private StageMotion() {}

	public static double size(double seconds) {
		return 1 - SMALLER_BY * SHRUNK.at(seconds);
	}

	public static double top(double seconds) {
		return LOWER_BY * SHRUNK.at(seconds);
	}

	public static double cardSize(double seconds) {
		return 1 + CARD_LARGER_BY * SHRUNK.at(seconds);
	}

	public static double fade(double seconds) {
		return 1 - FADE_OUT.progress(seconds);
	}

	public static boolean hasRays(double seconds) {
		return RAYS.contains(seconds);
	}

	public static double rayStrength(double seconds) {
		return RAY_STRENGTH.at(seconds);
	}

	public static double rayTurn(double seconds) {
		return RAY_DEGREES_PER_SECOND * (seconds - RAYS_UPRIGHT_AT);
	}
}
