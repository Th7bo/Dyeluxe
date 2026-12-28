package com.dyeluxe.badge;

import com.dyeluxe.Dyeluxe;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

enum PictureBadge implements Badge {
	SHIORIKO("shioriko", '\uE000'),
	KACHIMACHI("kachimachi", '\uE001');

	private static final Identifier FONT = Dyeluxe.id("badge");

	private final String id;
	private final char picture;

	PictureBadge(String id, char picture) {
		this.id = id;
		this.picture = picture;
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

	@Override
	public Component shown() {
		return PictureText.of(picture, FONT);
	}
}
