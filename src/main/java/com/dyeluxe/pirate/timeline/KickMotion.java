package com.dyeluxe.pirate.timeline;

public final class KickMotion {
	static final KickMotion NONE = new KickMotion();
	static final KickMotion ON_THE_JINGLE = new KickMotion(.65, .8, .95);

	private static final double LENGTH = .14;
	private static final double DEGREES = 6;
	private static final double GROWTH = .06;

	private final double[] times;

	private KickMotion(double... times) {
		this.times = times;
	}

	public double tilt(double seconds) {
		double tilt = 0;
		double degrees = DEGREES;
		for (double kickTime : times) {
			tilt += degrees * strength(seconds, kickTime);
			degrees = -degrees;
		}
		return tilt;
	}

	public double size(double seconds) {
		double strongest = 0;
		for (double kickTime : times) strongest = Math.max(strongest, strength(seconds, kickTime));
		return 1 + GROWTH * strongest;
	}

	private static double strength(double seconds, double kickTime) {
		double sinceKick = seconds - kickTime;
		if (sinceKick < 0 || sinceKick >= LENGTH) return 0;
		return Math.pow(1 - sinceKick / LENGTH, 2);
	}
}
