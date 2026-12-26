package com.dyeluxe.pirate.timeline;

import com.dyeluxe.render.HeadAngle;

import static com.dyeluxe.render.Easing.easeOut;

public final class SpinMotion {
	private static final double FULL_TURN = 360;
	private static final TimeSpan SPIN_IN = new TimeSpan(1.55, 2.3);
	private static final TimeSpan START_FLOATING = new TimeSpan(2.05, 2.7);
	private static final TimeSpan STOP_FLOATING = new TimeSpan(5.1, 6.0);
	private static final double YAW_SWAY = 11;
	private static final double YAW_SWAY_SPEED = 1.15;
	private static final double PITCH_SWAY = 5;
	private static final double PITCH_SWAY_SPEED = .85;
	private static final double PITCH_SWAY_START = 1;
	private static final double ROLL_SWAY = 3;
	private static final double ROLL_SWAY_SPEED = .7;
	private static final double BOB = 6;
	private static final double BOB_SPEED = 1.6;

	private SpinMotion() {}

	public static HeadAngle turn(double seconds) {
		double spinLeft = FULL_TURN * (1 - easeOut(SPIN_IN.progress(seconds)));
		double yaw = spinLeft + sway(seconds, YAW_SWAY, YAW_SWAY_SPEED, 0);
		double pitch = sway(seconds, PITCH_SWAY, PITCH_SWAY_SPEED, PITCH_SWAY_START);
		double roll = sway(seconds, ROLL_SWAY, ROLL_SWAY_SPEED, 0);
		return new HeadAngle((float) yaw, (float) pitch, (float) roll);
	}

	public static double upDown(double seconds) {
		return sway(seconds, BOB, BOB_SPEED, 0);
	}

	private static double sway(double seconds, double distance, double speed, double start) {
		double floating = START_FLOATING.progress(seconds) * (1 - easeOut(STOP_FLOATING.progress(seconds)));
		return floating * distance * Math.sin((seconds - START_FLOATING.start()) * speed + start);
	}
}
