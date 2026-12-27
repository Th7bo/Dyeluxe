package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.ShadedCard;
import com.dyeluxe.pirate.shape.ShapeDetails;
import com.dyeluxe.pirate.table.TableCard;
import com.dyeluxe.pirate.timeline.CardMotion;
import com.dyeluxe.pirate.timeline.StageMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class CardLayer {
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
		drawCards(graphics, frame, cards, PopupFrame.CARD_Y, CardMotion.landedTilt(time), size, 1, 1, ShadedCard.AT_REST);
	}

	private static void drawCards(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards, double height, double tilt,
			double size, double opacity, double shadow, ShapeDetails details) {
		Matrix3x2fStack pose = graphics.pose();
		for (TableCard card : cards) {
			pose.pushMatrix();
			pose.translate((float) card.middleX(), (float) (card.middleY() - PopupFrame.CARD_Y + height));
			pose.rotate((float) Math.toRadians(tilt));
			pose.scale((float) (size * card.size()));
			ShadedCard.draw(graphics, frame.colours, frame.fade * opacity, shadow, details);
			pose.popMatrix();
		}
	}
}
