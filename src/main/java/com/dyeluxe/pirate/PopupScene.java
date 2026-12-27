package com.dyeluxe.pirate;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface PopupScene {
	void layOut();

	void draw(GuiGraphicsExtractor graphics, double seconds);
}
