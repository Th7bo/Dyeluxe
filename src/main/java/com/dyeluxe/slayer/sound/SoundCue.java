package com.dyeluxe.slayer.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;

record SoundCue(double seconds, SoundEvent sound, float pitch, float volume) {
	void play(Minecraft client) {
		client.getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch, volume));
	}
}
