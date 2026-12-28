package com.dyeluxe.badge;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

import java.util.ArrayList;
import java.util.List;

final class OnlineBadges {
	record Wearer(String name, Badge badge) {}

	private static final long NANOS_PER_TICK = 50_000_000;

	private List<Wearer> wearers = List.of();
	private long lookedAt;

	List<Wearer> now() {
		long now = System.nanoTime();
		if (lookedAt == 0 || now - lookedAt >= NANOS_PER_TICK) {
			lookedAt = now;
			wearers = look();
		}
		return wearers;
	}

	private static List<Wearer> look() {
		ClientPacketListener connection = Minecraft.getInstance().getConnection();
		if (connection == null) return List.of();
		List<Wearer> found = new ArrayList<>();
		for (PlayerInfo online : connection.getOnlinePlayers()) {
			Badge badge = BadgeOwners.badgeOf(online.getProfile().id());
			if (badge != null) found.add(new Wearer(online.getProfile().name(), badge));
		}
		return found;
	}
}
