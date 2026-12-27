package com.dyeluxe.pirate.table;

record CardGrid(CardRoom room, int cards, int rows, int longestRow, double size) {
	static CardGrid of(CardRoom room, int cards) {
		CardGrid best = withRows(room, cards, 1);
		for (int rows = 2; rows <= cards; rows++) {
			CardGrid next = withRows(room, cards, rows);
			if (next.size <= best.size) return best;
			best = next;
		}
		return best;
	}

	private static CardGrid withRows(CardRoom room, int cards, int rows) {
		int longestRow = Math.ceilDiv(cards, rows);
		double fitsAcross = room.limit().width() / (longestRow * room.spacing().fromCardToCard());
		double fitsDown = room.limit().height() / (rows * room.spacing().fromRowToRow());
		return new CardGrid(room, cards, rows, longestRow, Math.min(1, Math.min(fitsAcross, fitsDown)));
	}

	double middleX(int card) {
		int inThisRow = Math.min(longestRow, cards - row(card) * longestRow);
		double placesFromMiddle = card % longestRow - (inThisRow - 1) / 2.0;
		return placesFromMiddle * room.spacing().fromCardToCard() * size;
	}

	double middleY(int card) {
		int rowsBelow = rows - 1 - row(card);
		return room.bottom() - (room.card().height() / 2 + rowsBelow * room.spacing().fromRowToRow()) * size;
	}

	private int row(int card) {
		return card / longestRow;
	}
}
