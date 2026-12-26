package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.timeline.CardMotion;
import com.dyeluxe.pirate.timeline.StageMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class CardLayer {
	private static final int SHADOW_RIGHT = 4;
	private static final int SHADOW_DOWN = 18;
	private static final ShapeDetails LANDED = ShapeDetails.card(0, 0);

	private CardLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		if (CardMotion.isFlying(frame.seconds)) drawFlying(graphics, frame, cards);
		else if (CardMotion.hasLanded(frame.seconds)) drawLanded(graphics, frame, cards);
	}

	private static void drawFlying(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		double time = frame.seconds;
		ShapeDetails details = ShapeDetails.card(CardMotion.charge(time), CardMotion.bulge(time));
		drawCards(graphics, frame, cards, CardMotion.flyHeight(time), CardMotion.shake(time) + frame.kickTilt,
				CardMotion.flySize(time) * frame.kickSize, CardMotion.flyOpacity(time), 1 - CardMotion.charge(time), details);
	}

	private static void drawLanded(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		double time = frame.seconds;
		double size = CardMotion.landedSize(time) * StageMotion.cardSize(time);
		drawCards(graphics, frame, cards, PopupFrame.CARD_Y, CardMotion.landedTilt(time), size, 1, 1, LANDED);
	}

	private static void drawCards(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards, double height, double tilt,
			double size, double opacity, double shadow, ShapeDetails details) {
		Matrix3x2fStack pose = graphics.pose();
		for (TableCard card : cards) {
			pose.pushMatrix();
			pose.translate((float) card.middleX, (float) (card.middleY - PopupFrame.CARD_Y + height));
			pose.rotate((float) Math.toRadians(tilt));
			pose.scale((float) (size * card.size));
			drawShadow(graphics, frame, frame.fade * opacity * shadow);
			ShapeBrush.draw(graphics, PopupShape.CARD, frame.colours, frame.fade * opacity, details);
			pose.popMatrix();
		}
	}

	private static void drawShadow(GuiGraphicsExtractor graphics, PopupFrame frame, double opacity) {
		Matrix3x2fStack pose = graphics.pose();
		pose.pushMatrix();
		pose.translate(SHADOW_RIGHT, SHADOW_DOWN);
		ShapeBrush.draw(graphics, PopupShape.SHADOW, frame.colours, opacity);
		pose.popMatrix();
	}
}
