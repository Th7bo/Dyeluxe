package com.dyeluxe.pirate.subject;

import com.dyeluxe.dye.DyeLooks;
import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.timeline.PopupPace;
import net.minecraft.world.item.ItemStack;

public record PopupSubject(String id, String name, PopupColours colours, PopupPace pace,
		PopupPicture picture) {
	public static PopupSubject dye(String dyeName, int dyeColour) {
		PopupColours colours = PopupColours.ofDye(dyeColour);
		String name = DyeLooks.shortName(dyeName) + " Dye";
		return new PopupSubject(dyeName, name, colours, PopupPace.JINGLE, new DyeHeadPicture(dyeName, colours.main()));
	}

	public static PopupSubject item(String id, String name, ItemStack stack) {
		return new PopupSubject(id, name, PopupColours.TOKEN_GOLD, PopupPace.VIDEO, new ItemPicture(stack));
	}
}
