package com.dyeluxe.pirate.timeline;

import java.util.function.DoubleUnaryOperator;

import static com.dyeluxe.pirate.timeline.LeavingBeats.FADES_OUT;
import static com.dyeluxe.pirate.timeline.LeavingBeats.OVER;
import static com.dyeluxe.pirate.timeline.LeavingBeats.STAGE_IS_SMALL;
import static com.dyeluxe.pirate.timeline.LeavingBeats.STAGE_SHRINKS;

final class JingleBeats {
	private static final Beat START = new Beat(0, 0);
	private static final Beat CARD_LANDS = new Beat(1.2, 1.55);
	private static final Beat FOUND_POPS_UP = new Beat(1.85, 1.65);
	private static final Beat FOUND_IS_BIGGEST = new Beat(1.97, 1.85);
	private static final Beat NAME_POPS_UP = new Beat(2.0, 1.933);
	private static final Beat NAME_IS_BIGGEST = new Beat(2.14, 2.117);
	private static final Beat NAME_RESTS = new Beat(2.27, 2.28);
	private static final Beat WINGS_FLY_OUT = new Beat(2.15, 1.717);
	private static final Beat WINGS_ARRIVE = new Beat(2.47, 2.017);
	private static final Beat GHOST_FADES_IN = new Beat(2.4, 1.64);
	private static final Beat GHOST_IS_GONE = new Beat(5.5, 5);

	static final DoubleUnaryOperator CARD = Beat.through(START, CARD_LANDS, STAGE_SHRINKS, STAGE_IS_SMALL, FADES_OUT, OVER);
	static final DoubleUnaryOperator TEXT = Beat.through(START, FOUND_POPS_UP, FOUND_IS_BIGGEST,
			NAME_POPS_UP, NAME_IS_BIGGEST, NAME_RESTS, STAGE_SHRINKS, STAGE_IS_SMALL);
	static final DoubleUnaryOperator WINGS = Beat.through(START, WINGS_FLY_OUT, WINGS_ARRIVE, STAGE_IS_SMALL);
	static final DoubleUnaryOperator GHOST = Beat.through(START, GHOST_FADES_IN, GHOST_IS_GONE);

	private JingleBeats() {}
}
