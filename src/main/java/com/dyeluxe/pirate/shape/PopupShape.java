package com.dyeluxe.pirate.shape;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.render.OptionalPipelines;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderPipelines;

import java.util.Locale;

public enum PopupShape {
	RAYS(ShapeArea.around(1300)),
	BAND(ShapeArea.around(1)),
	SHADOW(ShapeArea.around(150)),
	CARD(ShapeArea.around(118)),
	HEAT(ShapeArea.around(1)),
	RING(ShapeArea.around(753)),
	FLASH(ShapeArea.around(478)),
	WING(new ShapeArea(-112, -234, 84, 4)),
	WING_BLOCK(new ShapeArea(-236, -155, -81, -49)),
	WING_STREAK(new ShapeArea(-456, -136, -96, -89)),
	NAME_GLOW(ShapeArea.around(1)),
	CONFETTI(new ShapeArea(0, 0, 1, 1)),
	GIZMO_WING(new ShapeArea(-112, -234, 84, 4), Gold.NONE),
	GIZMO_GLOW(ShapeArea.around(1), Gold.NONE);

	private enum Gold { OWN_COLOURS, NONE }

	private final ShapeArea area;
	private final RenderPipeline dyePipeline;
	private final RenderPipeline goldPipeline;

	PopupShape(ShapeArea area) {
		this(area, Gold.OWN_COLOURS);
	}

	PopupShape(ShapeArea area, Gold gold) {
		this.area = area;
		String shader = "popup_" + name().toLowerCase(Locale.ROOT);
		dyePipeline = OptionalPipelines.register(builder(shader).withLocation(Dyeluxe.id("pipeline/" + shader)).build());
		goldPipeline = gold == Gold.NONE ? dyePipeline : OptionalPipelines.register(builder(shader).withLocation(Dyeluxe.id("pipeline/" + shader + "_gold"))
				.withShaderDefine("TOKEN_GOLD").build());
	}

	private static RenderPipeline.Builder builder(String shader) {
		return RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
				.withVertexShader(Dyeluxe.id("core/popup"))
				.withFragmentShader(Dyeluxe.id("core/" + shader))
				.withVertexBinding(0, Corners.FORMAT)
				.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA));
	}

	private static final class Corners {
		private static final VertexFormat FORMAT = VertexFormat.builder(0)
				.addAttribute("Position", GpuFormat.RGB32_FLOAT)
				.addAttribute("UV0", GpuFormat.RG32_FLOAT)
				.addAttribute("Color", GpuFormat.RGBA8_UNORM)
				//? if >=26.3 {
				.addAttribute("UV3", GpuFormat.RG32_FLOAT)
				//?} else {
				/*.addAttribute("UV1", GpuFormat.R32_FLOAT)
				.addAttribute("UV2", GpuFormat.R32_FLOAT)
				*///?}
				.addAttribute("LineWidth", GpuFormat.R32_FLOAT)
				.build();
	}

	public static void init() {}

	ShapeArea area() {
		return area;
	}

	RenderPipeline pipeline(boolean gold) {
		return gold ? goldPipeline : dyePipeline;
	}
}
