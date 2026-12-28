package com.dyeluxe.gui.draw;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.render.Easing;
import com.mojang.blaze3d.platform.NativeImage;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

final class CornerTextures {
	private static final int WHITE = 0xFFFFFF;
	private static final int MOST_INSETS = 8;
	private static final int MIDDLE_PIXEL = 1;
	private static final int SOLID = 255;
	private static final double MIDDLE_OF_PIXEL = 0.5;
	private static final double SOFT_EDGE = 1.3;
	private static final double SOFT_OUTSIDE = 0.8;
	private static final Int2ObjectMap<Identifier> ROUND = new Int2ObjectOpenHashMap<>();
	private static final Int2ObjectMap<Identifier> SQUIRCLE = new Int2ObjectOpenHashMap<>();

	@FunctionalInterface
	private interface Shape {
		double opacity(double pixelX, double pixelY);
	}

	private CornerTextures() {}

	static int farCorner(int corner) {
		return corner + MIDDLE_PIXEL;
	}

	static int size(int corner) {
		return farCorner(corner) + corner;
	}

	static Identifier round(int radius) {
		return ROUND.computeIfAbsent(radius, CornerTextures::makeRound);
	}

	static Identifier squircle(int corner, int inset) {
		int key = corner * MOST_INSETS + inset;
		return SQUIRCLE.computeIfAbsent(key, unused -> makeSquircle(corner, inset));
	}

	private static Identifier makeRound(int radius) {
		Shape shape = (pixelX, pixelY) -> roundOpacity(pixelX, pixelY, radius);
		return register("corner_" + radius, "corner " + radius, paint(size(radius), shape));
	}

	static double roundOpacity(double pixelX, double pixelY, int radius) {
		int size = size(radius);
		double sideways = pixelX - nearestCentre(pixelX, size, radius);
		double upDown = pixelY - nearestCentre(pixelY, size, radius);
		double outside = Math.hypot(sideways, upDown) - radius;
		return Easing.clamp((SOFT_OUTSIDE - outside) / SOFT_EDGE);
	}

	private static Identifier makeSquircle(int corner, int inset) {
		Shape shape = (pixelX, pixelY) -> squircleOpacity(pixelX, pixelY, corner, inset);
		String name = "frame_corner_" + corner + "_" + inset;
		return register(name, name, paint(size(corner), shape));
	}

	static double squircleOpacity(double pixelX, double pixelY, int corner, int inset) {
		return Easing.clamp(depthInSquircle(pixelX, pixelY, corner) - inset + MIDDLE_OF_PIXEL);
	}

	private static NativeImage paint(int size, Shape shape) {
		NativeImage image = new NativeImage(size, size, true);
		int half = Math.ceilDiv(size, 2);
		for (int pixelY = 0; pixelY < half; pixelY++) {
			for (int pixelX = 0; pixelX < half; pixelX++) {
				double shown = shape.opacity(pixelX + MIDDLE_OF_PIXEL, pixelY + MIDDLE_OF_PIXEL);
				int opacity = (int) Math.round(shown * SOLID);
				paintInEveryCorner(image, pixelX, pixelY, ARGB.color(opacity, WHITE));
			}
		}
		return image;
	}

	private static void paintInEveryCorner(NativeImage image, int pixelX, int pixelY, int colour) {
		int last = image.getWidth() - 1;
		image.setPixel(pixelX, pixelY, colour);
		image.setPixel(last - pixelX, pixelY, colour);
		image.setPixel(pixelX, last - pixelY, colour);
		image.setPixel(last - pixelX, last - pixelY, colour);
	}

	private static double nearestCentre(double position, double size, double radius) {
		return Math.max(radius, Math.min(size - radius, position));
	}

	private static double depthInSquircle(double pixelX, double pixelY, int corner) {
		double size = size(corner);
		double sideways = Math.abs(pixelX - nearestCentre(pixelX, size, corner));
		double upDown = Math.abs(pixelY - nearestCentre(pixelY, size, corner));
		if (sideways == 0 || upDown == 0) return Math.min(Math.min(pixelX, size - pixelX), Math.min(pixelY, size - pixelY));
		double distance = Math.sqrt(Math.sqrt(square(square(sideways)) + square(square(upDown))));
		double steepness = Math.sqrt(square(cube(sideways)) + square(cube(upDown)));
		double slope = steepness / cube(distance);
		return (corner - distance) / slope;
	}

	private static double square(double value) {
		return value * value;
	}

	private static double cube(double value) {
		return value * value * value;
	}

	private static Identifier register(String file, String label, NativeImage image) {
		Identifier id = Dyeluxe.id("menu/" + file);
		Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(() -> "Dyeluxe " + label, image));
		return id;
	}
}
