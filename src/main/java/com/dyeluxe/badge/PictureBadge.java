package com.dyeluxe.badge;

import com.dyeluxe.Dyeluxe;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Util;

enum PictureBadge implements Badge {
	SHIORIKO("shioriko", '\uE000'),
	KACHIMACHI("kachimachi", '\uE001'),
	CATSTOP("catstop", '\uE100', 144, 7273);

	private static final Style ICON = Style.EMPTY
			.withFont(new FontDescription.Resource(Dyeluxe.id("badge")))
			.withColor(ChatFormatting.WHITE)
			.withBold(false)
			.withItalic(false)
			.withoutShadow();

	private final String id;
	private final char firstPicture;
	private final int pictures;
	private final long loopMillis;

	PictureBadge(String id, char picture) {
		this(id, picture, 1, 1);
	}

	PictureBadge(String id, char firstPicture, int pictures, long loopMillis) {
		this.id = id;
		this.firstPicture = firstPicture;
		this.pictures = pictures;
		this.loopMillis = loopMillis;
	}

	static PictureBadge byId(String id) {
		for (PictureBadge badge : values()) {
			if (badge.id.equals(id)) return badge;
		}
		return null;
	}

	String id() {
		return id;
	}

	long loopMillis() {
		return loopMillis;
	}

	@Override
	public Component shown() {
		return picture(Util.getMillis());
	}

	Component picture(long millis) {
		long index = millis % loopMillis * pictures / loopMillis;
		return Component.literal(String.valueOf((char) (firstPicture + index))).withStyle(ICON);
	}
}
