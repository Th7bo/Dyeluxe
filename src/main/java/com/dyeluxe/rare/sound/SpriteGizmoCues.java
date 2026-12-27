package com.dyeluxe.rare.sound;

import net.minecraft.sounds.SoundEvents;

import java.util.List;

final class SpriteGizmoCues {
	private static final double CARD_POPS = 0;
	private static final float WHOOSH_PITCH = 1.1f;
	private static final float WHOOSH_LOUDNESS = 2.4f;

	private static final double ITEM_LANDS = 0.9;
	private static final float BOOK_PITCH = 1;
	private static final float BOOK_LOUDNESS = 4.5f;

	private static final double NAME_SLIDES_IN = 1.55;
	private static final float CHIME_PITCH = 1;
	private static final float CHIME_LOUDNESS = 1.8f;

	private static final double CHIME_RINGS_ON = NAME_SLIDES_IN + 0.1;
	private static final float RING_PITCH = 1.2f;
	private static final float RING_LOUDNESS = 3;

	static final List<SoundCue> ALL = List.of(
			new SoundCue(CARD_POPS, SoundEvents.PHANTOM_FLAP, WHOOSH_PITCH, WHOOSH_LOUDNESS),
			new SoundCue(ITEM_LANDS, SoundEvents.CHISELED_BOOKSHELF_INSERT_ENCHANTED, BOOK_PITCH, BOOK_LOUDNESS),
			new SoundCue(NAME_SLIDES_IN, SoundEvents.AMETHYST_CLUSTER_PLACE, CHIME_PITCH, CHIME_LOUDNESS),
			new SoundCue(CHIME_RINGS_ON, SoundEvents.AMETHYST_BLOCK_RESONATE, RING_PITCH, RING_LOUDNESS));

	private SpriteGizmoCues() {}
}
