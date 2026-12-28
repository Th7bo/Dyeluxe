package com.dyeluxe.gui.draw;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fc;
import org.joml.Vector2f;

import java.util.List;

record RoundedShape(TextureSetup textureSetup, Matrix3x2fc pose, List<Piece> pieces, int colour,
		ScreenRectangle scissorArea, ScreenRectangle bounds) implements GuiElementRenderState {

	record Piece(int left, int top, int right, int bottom,
			float textureLeft, float textureTop, float textureRight, float textureBottom) {}

	static ScreenRectangle wholeArea(Matrix3x2fc pose, List<Piece> pieces) {
		int left = Integer.MAX_VALUE;
		int top = Integer.MAX_VALUE;
		int right = Integer.MIN_VALUE;
		int bottom = Integer.MIN_VALUE;
		for (Piece piece : pieces) {
			left = Math.min(left, piece.left());
			top = Math.min(top, piece.top());
			right = Math.max(right, piece.right());
			bottom = Math.max(bottom, piece.bottom());
		}
		Vector2f start = pose.transformPosition(left, top, new Vector2f());
		Vector2f end = pose.transformPosition(right, bottom, new Vector2f());
		int guiLeft = Mth.floor(start.x);
		int guiTop = Mth.floor(start.y);
		return new ScreenRectangle(guiLeft, guiTop, Mth.ceil(end.x) - guiLeft, Mth.ceil(end.y) - guiTop);
	}

	@Override
	public RenderPipeline pipeline() {
		return RenderPipelines.GUI_TEXTURED;
	}

	@Override
	public void buildVertices(VertexConsumer vertices) {
		for (Piece piece : pieces) {
			addCorner(vertices, piece.left(), piece.top(), piece.textureLeft(), piece.textureTop());
			addCorner(vertices, piece.left(), piece.bottom(), piece.textureLeft(), piece.textureBottom());
			addCorner(vertices, piece.right(), piece.bottom(), piece.textureRight(), piece.textureBottom());
			addCorner(vertices, piece.right(), piece.top(), piece.textureRight(), piece.textureTop());
		}
	}

	private void addCorner(VertexConsumer vertices, int across, int down, float textureAcross, float textureDown) {
		vertices.addVertexWith2DPose(pose, across, down).setUv(textureAcross, textureDown).setColor(colour);
	}
}
