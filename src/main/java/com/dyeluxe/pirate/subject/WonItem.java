package com.dyeluxe.pirate.subject;

import com.dyeluxe.totem.PopMode;

public final class WonItem {
	private final PopupSubject subject;
	private PopMode result;

	public WonItem(PopupSubject subject, PopMode result) {
		this.subject = subject;
		this.result = result;
	}

	public PopupSubject subject() {
		return subject;
	}

	public boolean isDoubled() {
		return result == PopMode.DOUBLED;
	}

	public boolean isDeleted() {
		return result == PopMode.DELETED;
	}

	boolean isFor(String id) {
		return subject.id().equals(id);
	}

	boolean changeResult(PopMode lateResult) {
		if (result != PopMode.NONE) return false;
		result = lateResult;
		return true;
	}
}
