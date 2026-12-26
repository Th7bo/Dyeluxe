package com.dyeluxe.pirate.subject;

import com.dyeluxe.render.HeadAngle;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SoundInstance;

import java.util.Random;

public interface PopupPicture {
	void draw(GuiGraphicsExtractor graphics, double width, HeadAngle turn, double opacity);

	SoundInstance breakSound();

	void breakAt(float centreX, float centreY, float cardSize, Random random);

	void drawPieces(GuiGraphicsExtractor graphics, double ticks);
}
