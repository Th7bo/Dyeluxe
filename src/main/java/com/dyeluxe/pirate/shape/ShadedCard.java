package com.dyeluxe.pirate.shape;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

public final class ShadedCard {
	public static final ShapeDetails AT_REST = ShapeDetails.card(0, 0);
	private static final int SHADOW_RIGHT = 4;
	private static final int SHADOW_DOWN = 18;

	private ShadedCard() {}

	public static void draw(GuiGraphicsExtractor graphics, PopupColours colours, double opacity, double shadow, ShapeDetails details) {
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(SHADOW_RIGHT, SHADOW_DOWN);
		ShapeBrush.draw(graphics, PopupShape.SHADOW, colours, opacity * shadow);
		pose.popMatrix();
		ShapeBrush.draw(graphics, PopupShape.CARD, colours, opacity, details);
	}
}
