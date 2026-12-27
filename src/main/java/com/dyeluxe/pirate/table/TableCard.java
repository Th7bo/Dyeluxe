package com.dyeluxe.pirate.table;

import com.dyeluxe.pirate.subject.PopupPicture;
import net.minecraft.util.Mth;

public final class TableCard {
	private final PopupPicture picture;
	final boolean breaks;
	private final CardRoom room;
	private final int place;
	private final int placeAfterBreak;
	private double middleX;
	private double middleY;
	private double size;

	TableCard(CardRoom room, PopupPicture picture, boolean breaks, int place, int placeAfterBreak) {
		this.room = room;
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
		middleY = Mth.lerp(spread, room.middleY(), endY);
		size = Mth.lerp(spread, 1, endSize);
	}

	public PopupPicture picture() {
		return picture;
	}

	public double middleX() {
		return middleX;
	}

	public double middleY() {
		return middleY;
	}

	public double size() {
		return size;
	}
}
