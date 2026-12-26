package com.dyeluxe.pirate;

import com.dyeluxe.pirate.timeline.PopupClock;
import net.minecraft.client.Minecraft;

interface PopupExtras {
	PopupExtras NONE = new PopupExtras() {};

	default void tick(Minecraft client, PopupClock clock, double seconds, boolean deleted) {}

	default void beforeDrawing() {}
}
