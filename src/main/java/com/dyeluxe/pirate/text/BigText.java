package com.dyeluxe.pirate.text;

import com.dyeluxe.render.Easing;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import org.joml.Matrix3x2fStack;

public record BigText(Component words, boolean shadow) {
	private static final double FAINTEST = .02;
	private static final int SOLID = 255;
	private static final int LETTER_ROWS = 7;

	public static BigText plain(String words) {
		return new BigText(Component.literal(words), true);
	}

	public static BigText bold(String words) {
		return new BigText(boldWords(words), true);
	}

	public static BigText boldWithoutShadow(String words) {
		return new BigText(boldWords(words), false);
	}

	private static Component boldWords(String words) {
		return Component.literal(words).withStyle(ChatFormatting.BOLD);
	}

	public double width(double letterHeight) {
		return font().width(words) * letterHeight / LETTER_ROWS;
	}

	public void draw(GuiGraphicsExtractor graphics, double middle, double top, double letterHeight, int colour, double opacity) {
		if (opacity < FAINTEST) return;
		int seenColour = ARGB.color((int) Math.round(Easing.clamp(opacity) * SOLID), colour);
		float size = (float) (letterHeight / LETTER_ROWS);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate((float) middle, (float) top);
		pose.scale(size, size);
		pose.translate(-(font().width(words) - 1) / 2f, 0);
		graphics.text(font(), words, 0, 0, seenColour, shadow);
		pose.popMatrix();
	}

	private static Font font() {
		return Minecraft.getInstance().font;
	}
}
