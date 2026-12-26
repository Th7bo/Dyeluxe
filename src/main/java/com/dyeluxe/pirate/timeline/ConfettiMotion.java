package com.dyeluxe.pirate.timeline;

public final class ConfettiMotion {
	private static final int BURST = 106;
	private static final TimeSpan FLYING = new TimeSpan(Keyframes.secondsAt(BURST - .5), Keyframes.secondsAt(163));
	private static final Keyframes OPACITY = Keyframes.of(BURST, .85, BURST + 1, 1);
	private static final Keyframes TRAVELLED = Keyframes.everyFrameFrom(BURST,
			.152, .224, .299, .362, .419, .469, .514, .551, .586, .621, .648, .674, .698, .721, .741, .76, .778, .795,
			.81, .825, .839, .852, .864, .876, .887, .897, .907, .916, .925, .933, .941, .949, .957, .964, .97, .977,
			.983, .989, .995, 1.001, 1.006, 1.011, 1.016, 1.021, 1.026, 1.03, 1.035, 1.039, 1.042, 1.046, 1.05, 1.055,
			1.06, 1.064, 1.068, 1.072);
	private static final Keyframes FALLEN = Keyframes.everyFrameFrom(BURST,
			-38.3, -33.3, -29.4, -25.5, -23.5, -21.7, -19.6, -16.9, -14.6, -13.4, -11.5, -10, -8.7, -7.2, -5.7, -4.6,
			-3.6, -3.1, -2.1, -1.3, -.5, .3, 1, 1.8, 2.5, 3.1, 3.6, 4.5, 5, 5.5, 5.9, 6.3, 7, 7.3, 7.9, 8.2, 8.6, 8.9,
			9.3, 9.6, 10, 10.2, 10.5, 10.8, 11.2, 11.5, 11.8, 12.2, 12.5, 12.7, 13, 13.3, 13.6, 13.9, 14.2, 14.5);
	private static final Keyframes SIZE = Keyframes.everyFrameFrom(BURST,
			1.679, 1.679, 1.669, 1.633, 1.602, 1.56, 1.524, 1.488, 1.452, 1.416, 1.382, 1.349, 1.314, 1.281, 1.249, 1.218,
			1.193, 1.165, 1.137, 1.111, 1.085, 1.058, 1.03, 1.003, .976, .95, .924, .897, .87, .843, .816, .786, .759,
			.735, .71, .684, .656, .63, .605, .579, .553, .526, .501, .477, .45, .423, .397, .371, .344, .316, .288,
			.26, .23, .196, .154, .103, .052, 0);
	private static final double CHANGE_STARTS = .15;
	private static final double CHANGE_LASTS = .9;

	private ConfettiMotion() {}

	public static boolean isFlying(double seconds) {
		return FLYING.contains(seconds);
	}

	public static double opacity(double seconds) {
		return OPACITY.at(seconds);
	}

	public static double travelled(double seconds) {
		return TRAVELLED.at(seconds);
	}

	public static double fallen(double seconds) {
		return FALLEN.at(seconds);
	}

	public static double size(double seconds) {
		return SIZE.at(seconds);
	}

	public static double changed(double travelled) {
		return (travelled - CHANGE_STARTS) / CHANGE_LASTS;
	}
}
