package com.dyeluxe.pirate.shape;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

public final class BlackBar {
	private static final double DARKNESS = .5;

	private BlackBar() {}

	public static void draw(GuiGraphicsExtractor graphics, PopupColours colours, double middleY, double halfWidth, double halfHeight, double opacity) {
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(0, (float) middleY);
		pose.scale((float) halfWidth, (float) halfHeight);
		ShapeBrush.draw(graphics, PopupShape.BAND, colours, DARKNESS * opacity);
		pose.popMatrix();
	}
}
