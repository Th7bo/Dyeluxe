package com.dyeluxe.rare.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

final class LoudSound {
	private static final float LOUDEST_COPY = 1;
	private static final float TOO_QUIET_TO_HEAR = 0.01f;
	private static final float LOWEST_BOOSTED_SLIDER = 0.03f;

	private LoudSound() {}

	static void play(SoundEvent sound, float pitch, float loudness) {
		Minecraft client = Minecraft.getInstance();
		SoundManager manager = client.getSoundManager();
		float slider = client.options.getFinalSoundSourceVolume(SoundSource.UI);
		long sameRecording = ThreadLocalRandom.current().nextLong();
		for (float volume : copies(loudness, slider)) manager.play(copy(sound, pitch, volume, sameRecording));
	}

	static List<Float> copies(float loudness, float slider) {
		List<Float> volumes = new ArrayList<>();
		if (slider <= 0) return volumes;
		float left = loudness * boost(slider);
		while (left > TOO_QUIET_TO_HEAR) {
			volumes.add(Math.min(left, LOUDEST_COPY));
			left -= LOUDEST_COPY;
		}
		return volumes;
	}

	private static float boost(float slider) {
		return (float) (1 / Math.sqrt(Math.max(slider, LOWEST_BOOSTED_SLIDER)));
	}

	private static SoundInstance copy(SoundEvent sound, float pitch, float volume, long recording) {
		return new SimpleSoundInstance(sound.location(), SoundSource.UI, volume, pitch, RandomSource.create(recording),
				false, 0, SoundInstance.Attenuation.NONE, 0, 0, 0, true);
	}
}
