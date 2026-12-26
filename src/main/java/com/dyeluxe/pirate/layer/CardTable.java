package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.pirate.timeline.TimeSpan;

import java.util.ArrayList;
import java.util.List;

import static com.dyeluxe.render.Easing.easeInOut;
import static com.dyeluxe.render.Easing.easeOut;

final class CardTable {
	private static final TimeSpan CARDS_SPREAD = new TimeSpan(1.40, 1.53);
	private static final TimeSpan REGROUP_AFTER_BREAK = new TimeSpan(.2, .65);

	private final List<TableCard> all = new ArrayList<>();
	private final List<TableCard> breaking;
	private final List<TableCard> staying;
	private final CardGrid beforeBreak;
	private final CardGrid afterBreak;
	private List<TableCard> shown = List.of();

	CardTable(WonItems items) {
		int stayingCards = 0;
		for (WonItem item : items.all()) {
			for (int card = 0; card < items.cardsFor(item); card++) {
				all.add(new TableCard(item.subject().picture(), item.isDeleted(), all.size(), stayingCards));
				if (!item.isDeleted()) stayingCards++;
			}
		}
		breaking = all.stream().filter(card -> card.breaks).toList();
		staying = all.stream().filter(card -> !card.breaks).toList();
		beforeBreak = CardGrid.of(all.size());
		afterBreak = CardGrid.of(Math.max(1, stayingCards));
	}

	void moveTo(PopupFrame frame) {
		double spread = easeOut(CARDS_SPREAD.progress(frame.seconds));
		double regrouped = easeInOut(REGROUP_AFTER_BREAK.progress(frame.sinceBreak));
		for (TableCard card : all) card.moveTo(beforeBreak, afterBreak, spread, regrouped);
		if (spread == 0) shown = all.subList(0, 1);
		else shown = frame.sinceBreak >= 0 ? staying : all;
	}

	List<TableCard> shown() {
		return shown;
	}

	List<TableCard> breaking() {
		return breaking;
	}

	int size() {
		return all.size();
	}
}
