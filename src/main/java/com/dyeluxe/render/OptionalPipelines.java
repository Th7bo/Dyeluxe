package com.dyeluxe.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
//? if >=26.3 {
import net.minecraft.client.renderer.RenderPipelines;
//?} else {
/*import com.dyeluxe.Dyeluxe;
import com.mojang.blaze3d.shaders.ShaderSource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
*///?}

/** Pipelines that the game can run without. One that does not compile is not drawn. */
public final class OptionalPipelines {
	private OptionalPipelines() {}

	//? if >=26.3 {
	public static RenderPipeline register(RenderPipeline pipeline) {
		return RenderPipelines.registerOptional(pipeline);
	}

	public static boolean works(RenderPipeline pipeline) {
		return RenderSystem.getCompiledPipelineNullable(pipeline) != null;
	}
	//?} else {
	/*// 26.2 has no optional pipelines: a registered one that does not compile fails the whole resource reload.
	private static final List<RenderPipeline> ALL = new ArrayList<>();
	private static final Set<RenderPipeline> WORKING = new HashSet<>();

	public static RenderPipeline register(RenderPipeline pipeline) {
		ALL.add(pipeline);
		return pipeline;
	}

	public static boolean works(RenderPipeline pipeline) {
		return WORKING.contains(pipeline);
	}

	public static void compile(ShaderSource shaders) {
		WORKING.clear();
		for (RenderPipeline pipeline : ALL) {
			if (RenderSystem.getDevice().precompilePipeline(pipeline, shaders).isValid()) WORKING.add(pipeline);
			else Dyeluxe.LOGGER.warn("[Dyeluxe] Could not compile the pipeline {}", pipeline.getLocation());
		}
	}
	*///?}
}
