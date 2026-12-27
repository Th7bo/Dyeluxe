package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeArea;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.table.TableCard;
import com.dyeluxe.pirate.timeline.ImpactMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

import static com.dyeluxe.render.Easing.progress;

final class ImpactLayer {
	static final int IMPACT_Y = 228;
	private static final double FLASH_Y = 229.5;
	private static final double GLOW_ROOM = 330;
	private static final int MOST_SEPARATE_RINGS = 2;
	private static final double RINGS_START_JOINING = 110;
	private static final double RINGS_ARE_JOINED = 300;

	private ImpactLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		if (ImpactMotion.hasFlash(frame.seconds)) drawFlash(graphics, frame);
		if (ImpactMotion.hasRing(frame.seconds)) drawRings(graphics, frame, cards);
	}

	private static void drawRings(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		double outer = ImpactMotion.ringOuter(frame.seconds);
		boolean crowded = cards.size() > MOST_SEPARATE_RINGS;
		double joined = crowded ? progress(outer, RINGS_START_JOINING, RINGS_ARE_JOINED) : 0;
		if (joined < 1) {
			for (TableCard card : cards) drawRing(graphics, frame, card.middleX(), card.middleY(), card.size(), 1 - joined);
		}
		if (joined > 0) drawRing(graphics, frame, 0, PopupFrame.CARD_Y, 1, joined);
	}

	private static void drawRing(GuiGraphicsExtractor graphics, PopupFrame frame, double middleX, double middleY,
			double size, double strength) {
		double time = frame.seconds;
		double outer = ImpactMotion.ringOuter(time);
		ShapeDetails ring = ShapeDetails.ring(ImpactMotion.ringInner(time), outer);
		double opacity = frame.fade * ImpactMotion.ringStrength(time) * strength;
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate((float) middleX, (float) middleY);
		pose.scale((float) size);
		pose.translate(0, IMPACT_Y - (float) PopupFrame.CARD_Y);
		ShapeBrush.draw(graphics, PopupShape.RING, frame.colours, opacity, ring, ShapeArea.around(outer + GLOW_ROOM));
		pose.popMatrix();
	}

	private static void drawFlash(GuiGraphicsExtractor graphics, PopupFrame frame) {
		double halfLength = ImpactMotion.flashHalfLength(frame.seconds);
		ShapeArea area = new ShapeArea(-halfLength, -GLOW_ROOM, halfLength, GLOW_ROOM);
		double opacity = frame.fade * ImpactMotion.flashStrength(frame.seconds);
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(0, (float) FLASH_Y);
		ShapeBrush.draw(graphics, PopupShape.FLASH, frame.colours, opacity, ShapeDetails.flash(halfLength), area);
		pose.popMatrix();
	}
}
