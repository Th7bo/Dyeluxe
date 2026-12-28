package com.dyeluxe.badge.upload;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.mixin.FontManagerAccessor;
import com.dyeluxe.mixin.MinecraftAccessor;
import com.mojang.blaze3d.font.GlyphProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.FontOption;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.GlyphStitcher;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

final class PictureFont implements AutoCloseable {
	private static int namesUsed;

	private final CompletableFuture<PictureProvider> provider;
	private Identifier name;
	private FontSet font;

	PictureFont(UploadedPicture picture) {
		provider = CompletableFuture.supplyAsync(() -> read(picture), Util.backgroundExecutor());
	}

	private static PictureProvider read(UploadedPicture picture) {
		try {
			return PictureProvider.read(PictureFiles.read(picture), picture);
		} catch (IOException | RuntimeException error) {
			Dyeluxe.LOGGER.warn("[Dyeluxe] Could not show a badge picture: {}", error.getMessage());
			return null;
		}
	}

	void addToGame() {
		PictureProvider ready = provider.getNow(null);
		if (ready == null || isInGame()) return;
		name = Dyeluxe.id("uploaded/" + namesUsed++);
		font = new FontSet(new GlyphStitcher(Minecraft.getInstance().getTextureManager(), name));
		font.reload(List.of(new GlyphProvider.Conditional(ready, FontOption.Filter.ALWAYS_PASS)), Set.of());
		gameFonts().put(name, font);
	}

	boolean isInGame() {
		return font != null && gameFonts().get(name) == font;
	}

	Identifier name() {
		return name;
	}

	@Override
	public void close() {
		if (isInGame()) {
			gameFonts().remove(name);
			font.close();
		}
		provider.thenAccept(read -> {
			if (read != null) read.close();
		});
	}

	private static Map<Identifier, FontSet> gameFonts() {
		MinecraftAccessor game = (MinecraftAccessor) Minecraft.getInstance();
		return ((FontManagerAccessor) game.dyeluxe$fontManager()).dyeluxe$fontSets();
	}
}
