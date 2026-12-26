package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.subject.PopupPicture;
import net.minecraft.util.Mth;

final class TableCard {
	final PopupPicture picture;
	final boolean breaks;
	private final int place;
	private final int placeAfterBreak;
	double middleX;
	double middleY;
	double size;

	TableCard(PopupPicture picture, boolean breaks, int place, int placeAfterBreak) {
		this.picture = picture;
		this.breaks = breaks;
		this.place = place;
		this.placeAfterBreak = placeAfterBreak;
	}

	void moveTo(CardGrid before, CardGrid after, double spread, double regrouped) {
		double endX = before.middleX(place);
		double endY = before.middleY(place);
		double endSize = before.size();
		if (!breaks) {
			endX = Mth.lerp(regrouped, endX, after.middleX(placeAfterBreak));
			endY = Mth.lerp(regrouped, endY, after.middleY(placeAfterBreak));
			endSize = Mth.lerp(regrouped, endSize, after.size());
		}
		middleX = spread * endX;
		middleY = Mth.lerp(spread, PopupFrame.CARD_Y, endY);
		size = Mth.lerp(spread, 1, endSize);
	}
}
