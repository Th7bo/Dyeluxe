package com.dyeluxe.render;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2fStack;
import org.joml.Vector2f;

record Place3D(int left, int top, int right, int bottom, float zoom, float offsetX, float offsetY, ScreenRectangle visible) {
	static Place3D around(GuiGraphicsExtractor graphics, float box, ScreenRectangle clip) {
		Matrix3x2fStack pose = graphics.pose();
		Vector2f centre = pose.transformPosition(0, 0, new Vector2f());
		float zoom = (float) Math.hypot(pose.m00, pose.m01);
		int halfBox = Math.max(1, Math.round(box * zoom / 2));
		int left = (int) Math.floor(centre.x) - halfBox;
		int top = (int) Math.floor(centre.y) - halfBox;
		int width = 2 * halfBox;
		ScreenRectangle visible = Renderer3D.visiblePart(left, top, width, width, clip);
		if (visible == null) return null;
		return new Place3D(left, top, left + width, top + width, zoom,
				centre.x - (left + halfBox), centre.y - (top + halfBox), visible);
	}
}
