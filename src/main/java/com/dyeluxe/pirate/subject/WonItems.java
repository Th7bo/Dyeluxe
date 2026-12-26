package com.dyeluxe.pirate.subject;

import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.timeline.PopupPace;
import com.dyeluxe.totem.PopMode;

import java.util.List;

public final class WonItems {
	private final List<WonItem> items;

	public WonItems(List<WonItem> items) {
		this.items = List.copyOf(items);
	}

	public static WonItems one(PopupSubject subject, PopMode result) {
		return new WonItems(List.of(new WonItem(subject, result)));
	}

	public List<WonItem> all() {
		return items;
	}

	public List<WonItem> kept() {
		return items.stream().filter(item -> !item.isDeleted()).toList();
	}

	public PopupPace pace() {
		return items.getFirst().subject().pace();
	}

	public PopupColours colours() {
		return items.getFirst().subject().colours();
	}

	public boolean allDeleted() {
		return items.stream().allMatch(WonItem::isDeleted);
	}

	public int cardsFor(WonItem item) {
		boolean onlyItem = items.size() == 1;
		return item.isDoubled() || item.isDeleted() && onlyItem ? 2 : 1;
	}

	public boolean include(String id) {
		return items.stream().anyMatch(item -> item.isFor(id));
	}

	public boolean changeResult(String id, PopMode lateResult) {
		for (WonItem item : items) {
			if (item.isFor(id) && item.changeResult(lateResult)) return true;
		}
		return false;
	}
}
