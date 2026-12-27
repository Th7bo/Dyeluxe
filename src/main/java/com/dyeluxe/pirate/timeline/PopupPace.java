package com.dyeluxe.pirate.timeline;

import java.util.function.DoubleUnaryOperator;

public enum PopupPace {
	VIDEO(PopupClock.VIDEO, KickMotion.NONE, VideoBeats.ALL, VideoBeats.ALL, VideoBeats.ALL, VideoBeats.ALL),
	JINGLE(PopupClock.JINGLE, KickMotion.ON_THE_JINGLE, JingleBeats.CARD, JingleBeats.TEXT,
			JingleBeats.WINGS, JingleBeats.GHOST),
	GIZMO(PopupClock.GIZMO, KickMotion.NONE, DoubleUnaryOperator.identity(), DoubleUnaryOperator.identity(),
			DoubleUnaryOperator.identity(), DoubleUnaryOperator.identity());

	private final PopupClock clock;
	private final KickMotion kicks;
	private final DoubleUnaryOperator card;
	private final DoubleUnaryOperator text;
	private final DoubleUnaryOperator wings;
	private final DoubleUnaryOperator ghost;

	PopupPace(PopupClock clock, KickMotion kicks, DoubleUnaryOperator card, DoubleUnaryOperator text,
			DoubleUnaryOperator wings, DoubleUnaryOperator ghost) {
		this.clock = clock;
		this.kicks = kicks;
		this.card = card;
		this.text = text;
		this.wings = wings;
		this.ghost = ghost;
	}

	public PopupClock clock() {
		return clock;
	}

	public KickMotion kicks() {
		return kicks;
	}

	public double cardTime(double seconds) {
		return card.applyAsDouble(seconds);
	}

	public double textTime(double seconds) {
		return text.applyAsDouble(seconds);
	}

	public double wingTime(double seconds) {
		return wings.applyAsDouble(seconds);
	}

	public double ghostTime(double seconds) {
		return ghost.applyAsDouble(seconds);
	}
}
