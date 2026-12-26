package com.dyeluxe.pirate.subject;

import com.dyeluxe.render.Head3D;
import com.dyeluxe.render.HeadAngle;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

final class CardHead {
	static final int DRAWING_ROOM = 420;
	private static final double SHARE_OF_TOKEN = .9;
	static final int CORNER_TO_CORNER = 158;
	static final float SIZE = (float) (CORNER_TO_CORNER / Math.sqrt(2));

	private CardHead() {}

	static void draw(GuiGraphicsExtractor graphics, Identifier skin, double width, HeadAngle turn, double opacity) {
		HeadAngle angle = HeadAngle.INVENTORY.turned(turn);
		Head3D.draw(graphics, skin, (float) (width * SHARE_OF_TOKEN), DRAWING_ROOM, angle, opacity);
	}
}
