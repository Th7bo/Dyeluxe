package com.dyeluxe.slayer;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.config.Settings;
import com.dyeluxe.rare.DropPlayer;
import com.dyeluxe.rare.HelmetResult;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class SlayerDrops {
	private static final DropPlayer PLAYER = new DropPlayer("slayer_drop",
			Settings::slayerAnimation, Settings::slayerNames, client -> false);

	private SlayerDrops() {}

	public static void init() {
		PLAYER.init();
		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> client.execute(() -> {
			if (Settings.slayersAnimated()) warmHeads();
		}));
	}

	public static void warmHeads() {
		var skins = Minecraft.getInstance().getSkinManager();
		for (SlayerDrop drop : SlayerDrop.values()) drop.warmHead(skins);
	}

	public static void onMessage(Component message) {
		if (!Settings.slayersAnimated()) return;
		try {
			SlayerLine line = new SlayerLine(message);
			if (Settings.slayerHelmet() && animated(line.helmetResult())) playHelmetResult(line);
			if (animated(line.drop())) play(line);
		} catch (Exception error) {
			Dyeluxe.LOGGER.error("[Dyeluxe] Failed to play slayer drop animation", error);
		}
	}

	private static boolean animated(HelmetResult result) {
		return result != null && result.drop() instanceof SlayerDrop drop && animated(drop);
	}

	private static boolean animated(SlayerDrop drop) {
		return drop != null && drop.animated();
	}

	public static void play(SlayerLine line) {
		SlayerDrop drop = line.drop();
		if (drop != null) PLAYER.play(drop, line.title());
	}

	public static void playHelmetResult(SlayerLine line) {
		HelmetResult result = line.helmetResult();
		if (result != null) PLAYER.applyResult(result);
	}
}
