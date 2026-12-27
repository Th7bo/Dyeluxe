package com.dyeluxe.rare;

import com.dyeluxe.pirate.subject.PopupSubject;
import com.dyeluxe.pirate.subject.WonItem;
import com.dyeluxe.totem.PopMode;
import com.dyeluxe.totem.SmallItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.concurrent.Future;

record DropPop(RareDrop drop, DropTitle title, ItemStack stack, Future<?> skin, PopMode mode) {
	private static final int RED = 0xFF5555;

	private static final DropTitle DELETED_TITLE = new DropTitle("You Deleted", RED);

	static boolean applyResult(List<DropPop> pops, HelmetResult result) {
		for (int index = 0; index < pops.size(); index++) {
			DropPop pop = pops.get(index);
			if (pop.drop != result.drop() || pop.mode != PopMode.NONE) continue;
			pops.set(index, pop.with(result.mode()));
			return true;
		}
		return false;
	}

	DropPop with(PopMode newMode) {
		return new DropPop(drop, title, stack, skin, newMode);
	}

	boolean skinReady() {
		return skin == null || skin.isDone();
	}

	DropTitle shownTitle() {
		return mode == PopMode.DELETED ? DELETED_TITLE : title;
	}

	Component label() {
		var name = Component.literal(drop.label());
		return mode == PopMode.DOUBLED ? name.append(Component.literal(" x2").withStyle(ChatFormatting.GREEN)) : name;
	}

	SmallItem item() {
		return new SmallItem(stack, mode);
	}

	WonItem onPirateToken() {
		return new WonItem(PopupSubject.item(drop.name(), drop.shortLabel(), drop.rarityColour(), stack), mode);
	}

	WonItem onSpriteGizmo() {
		return new WonItem(PopupSubject.gizmo(drop.name(), drop.shortLabel(), drop.rarityColour(), stack), mode);
	}
}
