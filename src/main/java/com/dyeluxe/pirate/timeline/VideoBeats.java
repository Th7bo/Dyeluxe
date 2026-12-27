package com.dyeluxe.pirate.timeline;

import java.util.function.DoubleUnaryOperator;

import static com.dyeluxe.pirate.timeline.LeavingBeats.FADES_OUT;
import static com.dyeluxe.pirate.timeline.LeavingBeats.OVER;
import static com.dyeluxe.pirate.timeline.LeavingBeats.STAGE_IS_SMALL;
import static com.dyeluxe.pirate.timeline.LeavingBeats.STAGE_SHRINKS;

final class VideoBeats {
	private static final Beat START = Beat.sameAsVideo(0);
	private static final Beat EVERYTHING_HAS_LANDED = Beat.sameAsVideo(2.3);

	static final DoubleUnaryOperator ALL = Beat.through(
			START, EVERYTHING_HAS_LANDED, STAGE_SHRINKS, STAGE_IS_SMALL, FADES_OUT, OVER);

	private VideoBeats() {}
}
