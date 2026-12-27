package com.dyeluxe.rare.sound;

import net.minecraft.sounds.SoundEvent;

record SoundCue(double seconds, SoundEvent sound, float pitch, float loudness) {
	void play() {
		LoudSound.play(sound, pitch, loudness);
	}
}
