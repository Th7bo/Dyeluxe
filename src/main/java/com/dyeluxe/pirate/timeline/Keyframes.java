package com.dyeluxe.pirate.timeline;

import java.util.Arrays;
import java.util.stream.IntStream;

public final class Keyframes {
	private static final int FRAME = 0;
	private static final int NUMBERS_PER_KEY = 2;
	private static final double FRAMES_PER_SECOND = 60;
	private static final int FIRST_FRAME = 1;

	private final double[] frames;
	private final double[] values;

	private Keyframes(double[] frames, double[] values) {
		this.frames = frames;
		this.values = values;
	}

	static Keyframes everyFrameFrom(int firstFrame, double... values) {
		double[] frames = IntStream.range(0, values.length).mapToDouble(index -> firstFrame + index).toArray();
		return new Keyframes(frames, values);
	}

	static Keyframes of(double... framesAndValues) {
		int keys = framesAndValues.length / NUMBERS_PER_KEY;
		double[] frames = new double[keys];
		double[] values = new double[keys];
		for (int key = 0; key < keys; key++) {
			frames[key] = framesAndValues[key * NUMBERS_PER_KEY];
			values[key] = framesAndValues[key * NUMBERS_PER_KEY + 1];
		}
		return new Keyframes(frames, values);
	}

	static Keyframes ofSeconds(double... secondsAndValues) {
		double[] framesAndValues = secondsAndValues.clone();
		for (int index = 0; index < framesAndValues.length; index += NUMBERS_PER_KEY) {
			framesAndValues[index] = frameAt(framesAndValues[index]);
		}
		return of(framesAndValues);
	}

	static Keyframes column(double[][] rows, int column) {
		double[] frames = Arrays.stream(rows).mapToDouble(row -> row[FRAME]).toArray();
		double[] values = Arrays.stream(rows).mapToDouble(row -> row[column]).toArray();
		return new Keyframes(frames, values);
	}

	public static double secondsAt(double frame) {
		return (frame - FIRST_FRAME) / FRAMES_PER_SECOND;
	}

	private static double frameAt(double seconds) {
		return seconds * FRAMES_PER_SECOND + FIRST_FRAME;
	}

	double at(double seconds) {
		double frame = frameAt(seconds);
		int last = frames.length - 1;
		if (frame <= frames[0]) return values[0];
		if (frame >= frames[last]) return values[last];
		int found = Arrays.binarySearch(frames, frame);
		if (found >= 0) return values[found];
		int after = -found - 1;
		int before = after - 1;
		double between = (frame - frames[before]) / (frames[after] - frames[before]);
		return values[before] + (values[after] - values[before]) * between;
	}
}
