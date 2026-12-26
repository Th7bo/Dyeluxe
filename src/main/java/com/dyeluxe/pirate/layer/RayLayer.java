package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.timeline.StageMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

final class RayLayer {
	private RayLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame) {
		if (!StageMotion.hasRays(frame.seconds)) return;
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(0, ImpactLayer.IMPACT_Y);
		pose.rotate((float) Math.toRadians(StageMotion.rayTurn(frame.seconds)));
		ShapeBrush.draw(graphics, PopupShape.RAYS, frame.colours, frame.fade * StageMotion.rayStrength(frame.seconds));
		pose.popMatrix();
	}
}
