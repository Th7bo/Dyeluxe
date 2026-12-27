package com.dyeluxe.dungeon.drop;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.config.Settings;
import com.dyeluxe.dungeon.roll.CaseScreen;
import com.dyeluxe.rare.DropPlayer;
import com.dyeluxe.rare.HelmetResult;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;

public final class DungeonDrops {
	private static final DungeonChat CHAT = new DungeonChat();
	private static final DropPlayer PLAYER = new DropPlayer("dungeon_drop",
			Settings::dungeonAnimation, Settings::dungeonNames, DungeonDrops::chestCoversScreen);

	private DungeonDrops() {}

	public static void init() {
		PLAYER.init();
		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> client.execute(() -> {
			if (Settings.dungeonsAnimated()) warmHeads();
		}));
	}

	public static void warmHeads() {
		var skins = Minecraft.getInstance().getSkinManager();
		for (DungeonDrop drop : DungeonDrop.values()) drop.warmHead(skins);
	}

	private static boolean chestCoversScreen(Minecraft client) {
		Screen screen = client.gui.screen();
		return screen instanceof AbstractContainerScreen<?> || screen instanceof CaseScreen;
	}

	public static void onMessage(Component message) {
		if (!Settings.dungeonsAnimated()) return;
		try {
			if (Settings.dungeonHelmet()) playHelmetResult(message);
			play(message);
		} catch (Exception error) {
			Dyeluxe.LOGGER.error("[Dyeluxe] Failed to play dungeon drop animation", error);
		}
	}

	public static void play(Component message) {
		String myName = Minecraft.getInstance().getUser().getName();
		for (DungeonFind find : CHAT.read(message, myName, System.nanoTime())) PLAYER.play(find.drop(), find.title());
	}

	public static void playHelmetResult(Component message) {
		HelmetResult result = DungeonChat.helmetResult(message);
		if (result != null) PLAYER.applyResult(result);
	}
}
