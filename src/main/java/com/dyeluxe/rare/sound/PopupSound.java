package com.dyeluxe.rare.sound;

import com.dyeluxe.pirate.PopupExtras;
import com.dyeluxe.pirate.timeline.PopupClock;
import net.minecraft.client.Minecraft;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class PopupSound implements PopupExtras {
	private static final double HALF_A_TICK = 0.025;
	private static final double TOO_LATE = 0.25;

	private final Queue<SoundCue> waiting;

	private PopupSound(List<SoundCue> cues) {
		waiting = new ArrayDeque<>(cues);
	}

	public static PopupSound ofPirateToken() {
		return new PopupSound(PirateTokenCues.ALL);
	}

	public static PopupSound ofSpriteGizmo() {
		return new PopupSound(SpriteGizmoCues.ALL);
	}

	@Override
	public void tick(Minecraft client, PopupClock clock, double seconds, boolean deleted) {
		dueAt(seconds).forEach(SoundCue::play);
	}

	List<SoundCue> dueAt(double seconds) {
		List<SoundCue> due = new ArrayList<>();
		while (!waiting.isEmpty() && waiting.peek().seconds() <= seconds + HALF_A_TICK) {
			SoundCue cue = waiting.remove();
			boolean missedInAFreeze = seconds - cue.seconds() > TOO_LATE;
			if (!missedInAFreeze) due.add(cue);
		}
		return due;
	}
}
