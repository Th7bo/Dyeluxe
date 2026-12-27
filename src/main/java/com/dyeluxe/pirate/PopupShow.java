package com.dyeluxe.pirate;

import com.dyeluxe.pirate.gizmo.GizmoScene;
import com.dyeluxe.pirate.layer.TokenScene;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.pirate.timeline.PopupClock;
import com.dyeluxe.pirate.timeline.PopupPace;
import com.dyeluxe.totem.PopMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.concurrent.TimeUnit;

final class PopupShow {
	private static final long LONGEST_WAIT = TimeUnit.SECONDS.toNanos(5);
	private static final double NANOS_PER_SECOND = 1e9;

	private enum Stage { WAITING, PLAYING, OVER }

	private final WonItems items;
	private final PopupClock clock;
	private final PopupScene scene;
	private final PopupExtras extras;
	private final long askedAt = System.nanoTime();
	private volatile Stage stage = Stage.WAITING;
	private volatile long startedAt;

	PopupShow(WonItems items, boolean lootshared, PopupExtras extras) {
		this.items = items;
		clock = items.pace().clock();
		scene = items.pace() == PopupPace.GIZMO ? new GizmoScene(items) : new TokenScene(items, lootshared);
		this.extras = extras;
	}

	boolean isFor(String id) {
		return items.include(id);
	}

	void start() {
		if (stage != Stage.WAITING) return;
		startedAt = System.nanoTime();
		stage = Stage.PLAYING;
	}

	void stop() {
		stage = Stage.OVER;
	}

	boolean isBusy() {
		return stage == Stage.WAITING && System.nanoTime() - askedAt < LONGEST_WAIT || isPlaying() && seconds() < clock.length();
	}

	boolean isPlaying() {
		return stage == Stage.PLAYING;
	}

	double seconds() {
		return (System.nanoTime() - startedAt) / NANOS_PER_SECOND;
	}

	boolean revealedSince(long time) {
		return isPlaying() && startedAt >= time && clock.nameIsShown(seconds());
	}

	boolean changeResultLate(String id, PopMode lateResult) {
		if (stage != Stage.WAITING && !(isPlaying() && clock.canStillChangeResult(seconds()))) return false;
		if (!items.changeResult(id, lateResult)) return false;
		scene.layOut();
		return true;
	}

	CameraJolt.Turn jolt(float fieldOfView) {
		return isPlaying() ? CameraJolt.turn(items.pace(), seconds(), fieldOfView) : null;
	}

	void tick(Minecraft client) {
		if (isPlaying()) extras.tick(client, clock, seconds(), items.allDeleted());
	}

	void draw(GuiGraphicsExtractor graphics) {
		if (!isPlaying()) return;
		double seconds = seconds();
		if (clock.isOver(seconds, items.allDeleted())) {
			stop();
			return;
		}
		extras.beforeDrawing();
		scene.draw(graphics, seconds);
	}
}
