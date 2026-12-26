package com.dyeluxe.pirate.timeline;

public final class ImpactMotion {
	private static final TimeSpan RING = new TimeSpan(Keyframes.secondsAt(90), Keyframes.secondsAt(122));
	private static final Keyframes RING_OUTER = Keyframes.everyFrameFrom(90,
			0, 20, 54, 96, 139, 174, 220, 271, 325, 379, 428, 473, 513, 547, 578, 604, 627, 648, 665, 681, 693, 702,
			712, 721, 730, 737, 743, 748, 753);
	private static final Keyframes RING_INNER = Keyframes.everyFrameFrom(93,
			-20, 10, 60, 118, 172, 238, 302, 359, 411, 456, 496, 531, 562, 589, 613, 633, 652, 670, 686,
			696, 705, 714, 721, 727, 732, 737);
	private static final Keyframes RING_STRENGTH = Keyframes.of(
			106, 1, 107, .97, 108, .915, 109, .84, 110, .755, 111, .665, 112, .585, 113, .5, 114, .42,
			115, .34, 116, .275, 117, .215, 118, .165, 122, 0);

	private static final TimeSpan FLASH = new TimeSpan(Keyframes.secondsAt(87), Keyframes.secondsAt(103));
	private static final Keyframes FLASH_HALF_LENGTH = Keyframes.everyFrameFrom(87,
			101, 188, 299, 371, 417, 444, 459, 470, 476, 479);
	private static final Keyframes FLASH_STRENGTH = Keyframes.of(
			87, .1, 88, .3, 89, 1, 95, 1, 96, .8, 97, .55, 98, .36, 99, .23, 100, .12, 101, .05, 102, .02, 103, 0);

	private ImpactMotion() {}

	public static boolean hasRing(double seconds) {
		return RING.contains(seconds);
	}

	public static double ringOuter(double seconds) {
		return RING_OUTER.at(seconds);
	}

	public static double ringInner(double seconds) {
		return RING_INNER.at(seconds);
	}

	public static double ringStrength(double seconds) {
		return RING_STRENGTH.at(seconds);
	}

	public static boolean hasFlash(double seconds) {
		return FLASH.contains(seconds);
	}

	public static double flashHalfLength(double seconds) {
		return FLASH_HALF_LENGTH.at(seconds);
	}

	public static double flashStrength(double seconds) {
		return FLASH_STRENGTH.at(seconds);
	}
}
