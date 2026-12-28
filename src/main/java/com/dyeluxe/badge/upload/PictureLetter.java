package com.dyeluxe.badge.upload;

import com.mojang.blaze3d.font.GlyphBitmap;
import com.mojang.blaze3d.font.GlyphInfo;
import com.mojang.blaze3d.font.UnbakedGlyph;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.GpuTexture;
import net.minecraft.client.gui.font.glyphs.BakedGlyph;

record PictureLetter(NativeImage image) implements UnbakedGlyph, GlyphBitmap {
	private static final float SHOWN_HEIGHT = 10;
	private static final float ABOVE_THE_LINE = 8;
	private static final int SPACE_AFTER = 1;
	private static final int FULL_SIZE = 0;
	private static final int ONLY_LAYER = 0;

	@Override
	public GlyphInfo info() {
		return GlyphInfo.simple(Math.round(image.getWidth() / getOversample()) + SPACE_AFTER);
	}

	@Override
	public BakedGlyph bake(UnbakedGlyph.Stitcher stitcher) {
		return stitcher.stitch(info(), this);
	}

	@Override
	public int getPixelWidth() {
		return image.getWidth();
	}

	@Override
	public int getPixelHeight() {
		return image.getHeight();
	}

	@Override
	public float getOversample() {
		return image.getHeight() / SHOWN_HEIGHT;
	}

	@Override
	public float getBearingTop() {
		return ABOVE_THE_LINE;
	}

	@Override
	public boolean isColored() {
		return true;
	}

	@Override
	public void upload(int left, int top, GpuTexture sheet) {
		RenderSystem.getDevice().createCommandEncoder().writeToTexture(sheet, image, FULL_SIZE, ONLY_LAYER, left, top);
	}
}
