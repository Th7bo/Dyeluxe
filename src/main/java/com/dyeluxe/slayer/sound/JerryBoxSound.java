package com.dyeluxe.slayer.sound;

import com.dyeluxe.pirate.PopupExtras;
import com.dyeluxe.pirate.timeline.PopupClock;
import net.minecraft.client.Minecraft;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class JerryBoxSound implements PopupExtras {
	private static final double HALF_A_TICK = 0.025;
	private static final double TOO_LATE = 0.25;

	private final Queue<SoundCue> waiting = new ArrayDeque<>(JerryBoxCues.ALL);

	@Override
	public void tick(Minecraft client, PopupClock clock, double seconds, boolean deleted) {
		for (SoundCue cue : dueAt(seconds)) cue.play(client);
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
