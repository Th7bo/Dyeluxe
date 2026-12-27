package com.dyeluxe.slayer.sound;

import net.minecraft.sounds.SoundEvents;

import java.util.ArrayList;
import java.util.List;

final class JerryBoxCues {
	static final double CARD_BURSTS = 1.5;

	private static final int BASS_NOTES = 8;
	private static final double BETWEEN_BASS_NOTES = 0.1;
	private static final float FIRST_BASS_PITCH = 0.857f;
	private static final float EACH_BASS_NOTE_HIGHER = 1.053f;
	private static final float BASS_VOLUME = 1;

	private static final float BOOM_PITCH = 0.635f;
	private static final float BOOM_VOLUME = 0.5f;

	private static final double LEVEL_UP = CARD_BURSTS + 0.05;
	private static final float LEVEL_UP_PITCH = 1.286f;
	private static final float LEVEL_UP_VOLUME = 1;

	static final List<SoundCue> ALL = written();

	private JerryBoxCues() {}

	private static List<SoundCue> written() {
		List<SoundCue> cues = new ArrayList<>();
		float pitch = FIRST_BASS_PITCH;
		for (int notesLeft = BASS_NOTES; notesLeft > 0; notesLeft--) {
			double seconds = CARD_BURSTS - notesLeft * BETWEEN_BASS_NOTES;
			cues.add(new SoundCue(seconds, SoundEvents.NOTE_BLOCK_BASS.value(), pitch, BASS_VOLUME));
			pitch *= EACH_BASS_NOTE_HIGHER;
		}
		cues.add(new SoundCue(CARD_BURSTS, SoundEvents.GENERIC_EXPLODE.value(), BOOM_PITCH, BOOM_VOLUME));
		cues.add(new SoundCue(LEVEL_UP, SoundEvents.PLAYER_LEVELUP, LEVEL_UP_PITCH, LEVEL_UP_VOLUME));
		return List.copyOf(cues);
	}
}
