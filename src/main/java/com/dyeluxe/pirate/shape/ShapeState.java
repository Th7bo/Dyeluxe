package com.dyeluxe.pirate.shape;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2f;

record ShapeState(RenderPipeline pipeline, Matrix3x2f pose, ShapeArea area, boolean mirrored, int colour,
		ShapeDetails details, ScreenRectangle bounds) implements GuiElementRenderState {
	static ShapeState of(RenderPipeline pipeline, Matrix3x2f pose, ShapeArea area, boolean mirrored,
			int colour, ShapeDetails details) {
		int left = (int) Math.floor(area.left());
		int top = (int) Math.floor(area.top());
		int width = (int) Math.ceil(area.right()) - left;
		int height = (int) Math.ceil(area.bottom()) - top;
		ScreenRectangle bounds = new ScreenRectangle(left, top, width, height).transformMaxBounds(pose);
		return new ShapeState(pipeline, pose, area, mirrored, colour, details, bounds);
	}

	@Override
	public void buildVertices(VertexConsumer vertices) {
		corner(vertices, area.left(), area.top());
		corner(vertices, area.left(), area.bottom());
		corner(vertices, area.right(), area.bottom());
		corner(vertices, area.right(), area.top());
	}

	private void corner(VertexConsumer vertices, double across, double down) {
		vertices.addVertexWith2DPose(pose, (float) across, (float) down)
				.setUv((float) (mirrored ? -across : across), (float) down)
				.setColor(colour)
				//? if >=26.3 {
				.setUv3((float) details.first(), (float) details.second())
				//?} else {
				/*.setUv1(lowBits(details.first()), highBits(details.first()))
				.setUv2(lowBits(details.second()), highBits(details.second()))
				*///?}
				.setLineWidth((float) details.third());
	}

	//? if <26.3 {
	/*// 26.2 has no spare float pair, but UV1 and UV2 each take two shorts: together the 32 bits of one float.
	private static int lowBits(double value) {
		return Float.floatToRawIntBits((float) value) & 0xFFFF;
	}

	private static int highBits(double value) {
		return Float.floatToRawIntBits((float) value) >>> 16;
	}
	*///?}

	@Override
	public TextureSetup textureSetup() {
		return TextureSetup.noTexture();
	}

	@Override
	public ScreenRectangle scissorArea() {
		return null;
	}
}
