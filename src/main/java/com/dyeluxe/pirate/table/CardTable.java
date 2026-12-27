package com.dyeluxe.pirate.table;

import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.pirate.timeline.TimeSpan;

import java.util.ArrayList;
import java.util.List;

import static com.dyeluxe.render.Easing.easeInOut;
import static com.dyeluxe.render.Easing.easeOut;

public final class CardTable {
	private static final TimeSpan REGROUP_AFTER_BREAK = new TimeSpan(.2, .65);

	private final TimeSpan spreading;
	private final List<TableCard> all = new ArrayList<>();
	private final List<TableCard> breaking;
	private final List<TableCard> staying;
	private final CardGrid beforeBreak;
	private final CardGrid afterBreak;
	private List<TableCard> shown = List.of();

	public CardTable(WonItems items, CardRoom room, TimeSpan spreading) {
		this.spreading = spreading;
		int stayingCards = 0;
		for (WonItem item : items.all()) {
			for (int card = 0; card < items.cardsFor(item); card++) {
				all.add(new TableCard(room, item.subject().picture(), item.isDeleted(), all.size(), stayingCards));
				if (!item.isDeleted()) stayingCards++;
			}
		}
		breaking = all.stream().filter(card -> card.breaks).toList();
		staying = all.stream().filter(card -> !card.breaks).toList();
		beforeBreak = CardGrid.of(room, all.size());
		afterBreak = CardGrid.of(room, Math.max(1, stayingCards));
	}

	public void moveTo(double seconds, double sinceBreak) {
		double spread = easeOut(spreading.progress(seconds));
		double regrouped = easeInOut(REGROUP_AFTER_BREAK.progress(sinceBreak));
		for (TableCard card : all) card.moveTo(beforeBreak, afterBreak, spread, regrouped);
		if (spread == 0) shown = all.subList(0, 1);
		else shown = sinceBreak >= 0 ? staying : all;
	}

	public List<TableCard> shown() {
		return shown;
	}

	public List<TableCard> breaking() {
		return breaking;
	}
}
