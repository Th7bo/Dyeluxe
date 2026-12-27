package com.dyeluxe.pirate.gizmo;

import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.shape.ShadedCard;
import com.dyeluxe.pirate.table.CardRoom;
import com.dyeluxe.pirate.table.TableCard;
import com.dyeluxe.pirate.timeline.GizmoMotion;
import com.dyeluxe.render.HeadAngle;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class GizmoCards {
	private static final double CARD_Y = 187.75;
	private static final double CARD_WIDTH = 142;
	private static final double CARD_HEIGHT = 134;
	private static final double FROM_CARD_TO_CARD = 215;
	private static final double FROM_ROW_TO_ROW = 181;
	private static final double WIDEST = 1400;
	private static final double HIGHEST = 250;
	private static final double PICTURE_WIDTH = 147;
	private static final double TOKEN_WIDTH = 176;
	private static final double SMALLER_THAN_TOKEN_CARD = .787;
	private static final HeadAngle STRAIGHT = new HeadAngle(0, 0, 0);

	private static final CardRoom.Card CARD = new CardRoom.Card(CARD_WIDTH, CARD_HEIGHT, PICTURE_WIDTH / TOKEN_WIDTH);
	private static final CardRoom.Spacing SPACING = new CardRoom.Spacing(FROM_CARD_TO_CARD, FROM_ROW_TO_ROW);
	static final CardRoom ROOM = new CardRoom(CARD_Y, CARD, SPACING, new CardRoom.Limit(WIDEST, HIGHEST));

	private GizmoCards() {}

	static void drawCards(GuiGraphicsExtractor graphics, GizmoFrame frame, List<TableCard> cards) {
		Matrix3x2fStack pose = graphics.pose();
		for (TableCard card : cards) {
			pose.pushMatrix();
			moveTo(pose, frame, card);
			pose.scale((float) (SMALLER_THAN_TOKEN_CARD * GizmoMotion.cardSize(frame.seconds)));
			ShadedCard.draw(graphics, PopupColours.TOKEN_GOLD, frame.fade, 1, ShadedCard.AT_REST);
			pose.popMatrix();
		}
	}

	static void drawPictures(GuiGraphicsExtractor graphics, GizmoFrame frame, List<TableCard> cards) {
		double width = PICTURE_WIDTH * GizmoMotion.pictureSize(frame.seconds);
		double opacity = frame.fade * GizmoMotion.pictureOpacity(frame.seconds);
		Matrix3x2fStack pose = graphics.pose();
		for (TableCard card : cards) {
			pose.pushMatrix();
			moveTo(pose, frame, card);
			card.picture().draw(graphics, width, STRAIGHT, opacity);
			pose.popMatrix();
		}
	}

	private static void moveTo(Matrix3x2fStack pose, GizmoFrame frame, TableCard card) {
		pose.translate((float) card.middleX(), (float) (card.middleY() + GizmoMotion.cardBelowItsPlace(frame.seconds)));
		pose.scale((float) card.size());
	}
}
