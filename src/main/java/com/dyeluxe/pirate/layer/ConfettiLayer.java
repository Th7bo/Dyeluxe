package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.confetti.Shard;
import com.dyeluxe.pirate.confetti.ShardFile;
import com.dyeluxe.pirate.confetti.Spot;
import com.dyeluxe.pirate.confetti.Triangle;
import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.timeline.ConfettiMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class ConfettiLayer {
	private static final List<Shard> SHARDS = ShardFile.read();

	private ConfettiLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame) {
		if (!ConfettiMotion.isFlying(frame.seconds)) return;
		for (Shard shard : SHARDS) drawShard(graphics, frame, shard);
	}

	private static void drawShard(GuiGraphicsExtractor graphics, PopupFrame frame, Shard shard) {
		double travelled = ConfettiMotion.travelled(frame.seconds);
		double changed = ConfettiMotion.changed(travelled);
		double height = shard.middleY(travelled) + ConfettiMotion.fallen(frame.seconds);
		float size = (float) ConfettiMotion.size(frame.seconds);
		int colour = frame.colours.shard(shard.light(changed), shard.pale());
		Triangle triangle = shard.triangle(changed);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate((float) shard.middleX(travelled), (float) height);
		pose.scale(size, size);
		pose.mul(stretchedTo(triangle.isFlipped() ? triangle.flipped() : triangle));
		ShapeBrush.drawPlain(graphics, PopupShape.CONFETTI, colour, frame.fade * ConfettiMotion.opacity(frame.seconds));
		pose.popMatrix();
	}

	private static Matrix3x2f stretchedTo(Triangle triangle) {
		Spot corner = triangle.first();
		Spot right = triangle.second();
		Spot bottom = triangle.third();
		return new Matrix3x2f(
				(float) (right.across() - corner.across()), (float) (right.down() - corner.down()),
				(float) (bottom.across() - corner.across()), (float) (bottom.down() - corner.down()),
				(float) corner.across(), (float) corner.down());
	}
}
