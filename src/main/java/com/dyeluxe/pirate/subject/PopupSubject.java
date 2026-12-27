package com.dyeluxe.pirate.subject;

import com.dyeluxe.dye.DyeLooks;
import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.timeline.PopupPace;
import net.minecraft.world.item.ItemStack;

public record PopupSubject(String id, String name, PopupColours colours, PopupPace pace,
		PopupPicture picture) {
	private static final double TOKEN_HEAD = 1;
	private static final double GIZMO_HEAD = .8;

	public static PopupSubject dye(String dyeName, int dyeColour) {
		PopupColours colours = PopupColours.ofDye(dyeColour);
		String name = DyeLooks.shortName(dyeName) + " Dye";
		return new PopupSubject(dyeName, name, colours, PopupPace.JINGLE, new DyeHeadPicture(dyeName, colours.main()));
	}

	public static PopupSubject item(String id, String name, int rarityColour, ItemStack stack) {
		return new PopupSubject(id, name, PopupColours.ofToken(rarityColour), PopupPace.VIDEO, new ItemPicture(stack, TOKEN_HEAD));
	}

	public static PopupSubject gizmo(String id, String name, int rarityColour, ItemStack stack) {
		return new PopupSubject(id, name, PopupColours.ofGizmo(rarityColour), PopupPace.GIZMO, new ItemPicture(stack, GIZMO_HEAD));
	}
}
