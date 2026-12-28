package com.dyeluxe.badge;

import com.dyeluxe.hypixel.Hypixel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class NameBadges {
	private static final OnlineBadges ONLINE = new OnlineBadges();

	private NameBadges() {}

	public static Component onNametag(Entity entity, Component nametag) {
		if (nametag == null || !(entity instanceof Player player) || !Hypixel.featuresOn()) return nametag;
		Badge badge = BadgeOwners.badgeOf(player.getUUID());
		if (badge == null) return nametag;
		Component withBadge = BadgeText.afterName(nametag, player.getGameProfile().name(), badge.shown());
		return withBadge == nametag ? BadgeText.atEnd(nametag, badge.shown()) : withBadge;
	}

	public static Component inTabList(Component entry) {
		if (!Hypixel.featuresOn()) return entry;
		for (OnlineBadges.Wearer wearer : ONLINE.now()) {
			Component withBadge = BadgeText.afterName(entry, wearer.name(), wearer.badge().shown());
			if (withBadge != entry) return withBadge;
		}
		return entry;
	}
}
