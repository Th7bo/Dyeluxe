package com.dyeluxe.pirate.table;

public record CardRoom(double middleY, Card card, Spacing spacing, Limit limit) {
	public record Card(double width, double height, double pictureSize) {}

	public record Spacing(double fromCardToCard, double fromRowToRow) {}

	public record Limit(double width, double height) {}

	double bottom() {
		return middleY + card.height / 2;
	}
}
