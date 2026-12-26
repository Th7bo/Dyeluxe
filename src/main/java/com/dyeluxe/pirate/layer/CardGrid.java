package com.dyeluxe.pirate.layer;

record CardGrid(int cards, int rows, int longestRow, double size) {
	private static final double FROM_CARD_TO_CARD = 280;
	private static final double FROM_ROW_TO_ROW = 230;
	private static final double WIDEST = 1700;
	private static final double HIGHEST = 325;
	private static final double HALF_CARD_HEIGHT = 85;
	private static final double BOTTOM = PopupFrame.CARD_Y + HALF_CARD_HEIGHT;

	static CardGrid of(int cards) {
		CardGrid best = withRows(cards, 1);
		for (int rows = 2; rows <= cards; rows++) {
			CardGrid next = withRows(cards, rows);
			if (next.size <= best.size) return best;
			best = next;
		}
		return best;
	}

	private static CardGrid withRows(int cards, int rows) {
		int longestRow = Math.ceilDiv(cards, rows);
		double fitsAcross = WIDEST / (longestRow * FROM_CARD_TO_CARD);
		double fitsDown = HIGHEST / (rows * FROM_ROW_TO_ROW);
		return new CardGrid(cards, rows, longestRow, Math.min(1, Math.min(fitsAcross, fitsDown)));
	}

	double middleX(int card) {
		int inThisRow = Math.min(longestRow, cards - row(card) * longestRow);
		double placesFromMiddle = card % longestRow - (inThisRow - 1) / 2.0;
		return placesFromMiddle * FROM_CARD_TO_CARD * size;
	}

	double middleY(int card) {
		int rowsBelow = rows - 1 - row(card);
		return BOTTOM - (HALF_CARD_HEIGHT + rowsBelow * FROM_ROW_TO_ROW) * size;
	}

	private int row(int card) {
		return card / longestRow;
	}
}
