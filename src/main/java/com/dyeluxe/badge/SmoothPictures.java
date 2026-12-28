package com.dyeluxe.badge;

import com.dyeluxe.Dyeluxe;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.resources.Identifier;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class SmoothPictures {
	public static final float HALF_PIXEL = 0.5f;

	private static final Set<GpuTextureView> SHEETS = Collections.newSetFromMap(new WeakHashMap<>());

	private SmoothPictures() {}

	public static boolean isBadgeSheet(Identifier name) {
		return name.getNamespace().equals(Dyeluxe.id("badge").getNamespace());
	}

	public static void remember(GpuTextureView sheet) {
		SHEETS.add(sheet);
	}

	public static boolean contains(GpuTextureView sheet) {
		return SHEETS.contains(sheet);
	}

	public static GpuSampler sampler() {
		return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
	}
}
