package com.dyeluxe.rare.sound;

import net.minecraft.sounds.SoundEvents;

import java.util.ArrayList;
import java.util.List;

final class PirateTokenCues {
	static final double CARD_BURSTS = 1.5;

	private static final double CARD_FLIES_IN = 0;
	private static final float WHOOSH_PITCH = 1;
	private static final float WHOOSH_LOUDNESS = 2.5f;

	private static final int BASS_NOTES = 8;
	private static final double BETWEEN_BASS_NOTES = 0.1;
	private static final float FIRST_BASS_PITCH = 0.857f;
	private static final float EACH_BASS_NOTE_HIGHER = 1.053f;
	private static final float BASS_LOUDNESS = 1;

	private static final float WIND_PITCH = 0.5f;
	private static final float WIND_LOUDNESS = 0.9f;
	private static final float DRUM_PITCH = 0.5f;
	private static final float DRUM_LOUDNESS = 0.7f;
	private static final double SLAM_STARTS = CARD_BURSTS - 0.1;
	private static final float SLAM_PITCH = 0.6f;
	private static final float SLAM_LOUDNESS = 0.7f;

	static final List<SoundCue> ALL = written();

	private PirateTokenCues() {}

	private static List<SoundCue> written() {
		List<SoundCue> cues = new ArrayList<>();
		cues.add(new SoundCue(CARD_FLIES_IN, SoundEvents.PHANTOM_FLAP, WHOOSH_PITCH, WHOOSH_LOUDNESS));
		float pitch = FIRST_BASS_PITCH;
		for (int notesLeft = BASS_NOTES; notesLeft > 0; notesLeft--) {
			double seconds = CARD_BURSTS - notesLeft * BETWEEN_BASS_NOTES;
			cues.add(new SoundCue(seconds, SoundEvents.NOTE_BLOCK_BASS.value(), pitch, BASS_LOUDNESS));
			pitch *= EACH_BASS_NOTE_HIGHER;
		}
		cues.add(new SoundCue(SLAM_STARTS, SoundEvents.MACE_SMASH_GROUND, SLAM_PITCH, SLAM_LOUDNESS));
		cues.add(new SoundCue(CARD_BURSTS, SoundEvents.WIND_CHARGE_BURST.value(), WIND_PITCH, WIND_LOUDNESS));
		cues.add(new SoundCue(CARD_BURSTS, SoundEvents.NOTE_BLOCK_BASEDRUM.value(), DRUM_PITCH, DRUM_LOUDNESS));
		return List.copyOf(cues);
	}
}
