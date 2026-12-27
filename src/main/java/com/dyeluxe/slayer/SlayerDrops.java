package com.dyeluxe.slayer;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.config.Settings;
import com.dyeluxe.pirate.PiratePopup;
import com.dyeluxe.pirate.subject.WonItems;
import com.dyeluxe.slayer.sound.JerryBoxSound;
import com.dyeluxe.totem.ItemRow;
import com.dyeluxe.totem.PopMode;
import com.dyeluxe.totem.SmallItem;
import com.dyeluxe.totem.TotemPop;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;

import java.util.List;

public final class SlayerDrops {
	static final SlayerQueue QUEUE = new SlayerQueue();
	private static List<SlayerPop> showing = List.of();

	private SlayerDrops() {}

	public static void init() {
		HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Dyeluxe.id("slayer_drop"), new SlayerNames()::draw);
		ClientTickEvents.END_CLIENT_TICK.register(SlayerDrops::tick);
		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> client.execute(() -> {
			if (Settings.slayersAnimated()) warmHeads();
		}));
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(QUEUE::clear));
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

	private static boolean animated(SlayerHelmetResult result) {
		return result != null && animated(result.drop());
	}

	private static boolean animated(SlayerDrop drop) {
		return drop != null && drop.animated();
	}

	public static void play(SlayerLine line) {
		SlayerDrop drop = line.drop();
		if (drop == null) return;
		DropTitle title = line.title();
		Minecraft client = Minecraft.getInstance();
		client.execute(() -> {
			ItemStack stack = drop.stack();
			ResolvableProfile face = stack.get(DataComponents.PROFILE);
			var skin = face == null ? null : client.playerSkinRenderCache().lookup(face);
			QUEUE.add(new SlayerPop(drop, title, stack, skin, PopMode.NONE), System.nanoTime());
		});
	}

	public static void playHelmetResult(SlayerLine line) {
		SlayerHelmetResult result = line.helmetResult();
		if (result != null) Minecraft.getInstance().execute(() -> applyResult(result, System.nanoTime()));
	}

	static void applyResult(SlayerHelmetResult result, long now) {
		if (!QUEUE.applyResult(result) && !changePlaying(result)) QUEUE.keepForLater(result, now);
	}

	private static boolean changePlaying(SlayerHelmetResult result) {
		if (PiratePopup.changeResultLate(result.drop().name(), result.doubled())) return true;
		boolean changed = TotemPop.smallCanChange() && SlayerPop.applyResult(showing, result);
		if (changed) TotemPop.changeSmall(items());
		return changed;
	}

	private static void tick(Minecraft client) {
		if (!QUEUE.tick()) return;
		if (client.player == null || client.player.itemActivation().isActive() || PiratePopup.busy()) return;
		boolean pirateToken = Settings.slayerAnimation() == Settings.Animation.PIRATE;
		int mostShown = pirateToken ? SlayerQueue.MOST_WAITING : ItemRow.MOST;
		if (!QUEUE.skinsReady(mostShown)) return;
		try {
			List<SlayerPop> pops = QUEUE.take(mostShown);
			if (pirateToken) playPirateToken(pops);
			else playTotemPop(client, pops);
		} catch (Exception error) {
			showing = List.of();
			Dyeluxe.LOGGER.error("[Dyeluxe] Failed to play slayer drop animation", error);
		}
	}

	private static void playTotemPop(Minecraft client, List<SlayerPop> pops) {
		showing = pops;
		TotemPop.playSmall(client, items());
	}

	private static void playPirateToken(List<SlayerPop> pops) {
		showing = List.of();
		PiratePopup.play(new WonItems(pops.stream().map(SlayerPop::wonItem).toList()), new JerryBoxSound());
	}

	private static List<SmallItem> items() {
		return showing.stream().map(SlayerPop::item).toList();
	}

	static List<SlayerPop> showing() {
		return showing;
	}
}
