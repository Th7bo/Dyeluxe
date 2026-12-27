package com.dyeluxe.rare;

import com.dyeluxe.totem.ItemRow;
import com.dyeluxe.totem.PopMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

final class DropQueue {
	private static final long EARLY_RESULT_KEPT_FOR = TimeUnit.SECONDS.toNanos(1);
	private static final int WAIT_FOR_MORE_TICKS = 2;
	private static final int WAIT_FOR_SKINS_TICKS = 20;
	private static final int MOST_WAITING_ROWS = 4;
	static final int MOST_WAITING = MOST_WAITING_ROWS * ItemRow.MOST;

	private record EarlyResult(PopMode mode, long at) {}

	private final List<DropPop> waiting = new ArrayList<>();
	private final Map<RareDrop, EarlyResult> earlyResults = new HashMap<>();
	private int ticksLeft;

	void add(DropPop pop, long now) {
		if (waiting.size() >= MOST_WAITING) return;
		if (waiting.isEmpty()) ticksLeft = WAIT_FOR_MORE_TICKS;
		EarlyResult result = earlyResults.remove(pop.drop());
		boolean hasResult = result != null && now - result.at() <= EARLY_RESULT_KEPT_FOR;
		waiting.add(hasResult ? pop.with(result.mode()) : pop);
	}

	boolean applyResult(HelmetResult result) {
		return DropPop.applyResult(waiting, result);
	}

	void keepForLater(HelmetResult result, long now) {
		earlyResults.put(result.drop(), new EarlyResult(result.mode(), now));
	}

	boolean tick() {
		if (waiting.isEmpty()) return false;
		ticksLeft--;
		return ticksLeft <= 0;
	}

	boolean skinsReady(int mostShown) {
		if (ticksLeft <= -WAIT_FOR_SKINS_TICKS) return true;
		for (int index = 0; index < Math.min(mostShown, waiting.size()); index++) {
			if (!waiting.get(index).skinReady()) return false;
		}
		return true;
	}

	List<DropPop> take(int mostShown) {
		List<DropPop> row = new ArrayList<>();
		while (!waiting.isEmpty() && row.size() < mostShown) row.add(waiting.removeFirst());
		return row;
	}

	List<DropPop> waiting() {
		return waiting;
	}

	void clear() {
		waiting.clear();
		earlyResults.clear();
	}
}
