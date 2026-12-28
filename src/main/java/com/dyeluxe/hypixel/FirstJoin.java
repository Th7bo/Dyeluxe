package com.dyeluxe.hypixel;

import java.lang.ref.WeakReference;

public final class FirstJoin {
	private WeakReference<Object> current = new WeakReference<>(null);

	public boolean isNew(Object connection) {
		if (is(connection)) return false;
		current = new WeakReference<>(connection);
		return true;
	}

	boolean is(Object connection) {
		return current.get() == connection;
	}
}
