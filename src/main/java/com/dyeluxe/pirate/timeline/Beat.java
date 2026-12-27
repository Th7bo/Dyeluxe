package com.dyeluxe.pirate.timeline;

import java.util.function.DoubleUnaryOperator;

record Beat(double onScreen, double inTheVideo) {
	static Beat sameAsVideo(double seconds) {
		return new Beat(seconds, seconds);
	}

	static DoubleUnaryOperator through(Beat... beats) {
		double[] secondsAndVideoSeconds = new double[beats.length * 2];
		int next = 0;
		for (Beat beat : beats) {
			secondsAndVideoSeconds[next++] = beat.onScreen;
			secondsAndVideoSeconds[next++] = beat.inTheVideo;
		}
		return Keyframes.ofSeconds(secondsAndVideoSeconds)::at;
	}
}
