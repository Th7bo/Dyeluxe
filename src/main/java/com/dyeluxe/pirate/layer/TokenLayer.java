package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.shape.PopupShape;
import com.dyeluxe.pirate.shape.ShapeBrush;
import com.dyeluxe.pirate.table.TableCard;
import com.dyeluxe.pirate.timeline.CardMotion;
import com.dyeluxe.pirate.timeline.SpinMotion;
import com.dyeluxe.pirate.timeline.StageMotion;
import com.dyeluxe.pirate.timeline.TokenMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

import java.util.List;

final class TokenLayer {
	private static final double ABOVE_CARD_MIDDLE = 21;

	private TokenLayer() {}

	static void draw(GuiGraphicsExtractor graphics, PopupFrame frame, List<TableCard> cards) {
		double time = frame.seconds;
		if (!TokenMotion.isVisible(time)) return;
		double cardSize = StageMotion.cardSize(time);
		double width = TokenMotion.width(time) * cardSize;
		double aboveMiddle = ABOVE_CARD_MIDDLE * CardMotion.landedSize(time) * cardSize;
		Matrix3x2fStack pose = graphics.pose();
		for (TableCard card : cards) {
			pose.pushMatrix();
			pose.translate((float) card.middleX(), (float) card.middleY());
			pose.scale((float) card.size());
			pose.translate(0, (float) -aboveMiddle);
			pose.pushMatrix();
			pose.translate(0, (float) SpinMotion.upDown(time));
			card.picture().draw(graphics, width, SpinMotion.turn(time), frame.fade);
			pose.popMatrix();
			pose.scale((float) (width / 2), (float) (width / 2));
			ShapeBrush.draw(graphics, PopupShape.HEAT, frame.colours, frame.fade * TokenMotion.heat(time));
			pose.popMatrix();
		}
	}
}
