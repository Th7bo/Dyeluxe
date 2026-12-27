package com.dyeluxe.pirate.shape;

import com.dyeluxe.chat.ChatText;
import com.dyeluxe.render.Easing;
import net.minecraft.util.ARGB;

import static com.dyeluxe.render.ColourMix.mix;

public record PopupColours(int main, int name, int ghost, boolean gold) {
	public static final PopupColours TOKEN_GOLD = new PopupColours(0xF7A81B, 0xFFCB45, 0xFFB52E, true);

	private static final int GIZMO_GOLD = 0xE5AC49;
	private static final int WHITE = 0xFFFFFF;
	private static final double GHOST_LIGHTER_BY = .45;
	private static final int SHARD_GOLD = 0xFFB829;
	private static final int SHARD_HIGHLIGHT = 0xFFF4D0;
	private static final int SHARD_SHADE = 0x783400;

	public static PopupColours ofDye(int dyeColour) {
		int main = dyeColour & WHITE;
		return new PopupColours(main, ChatText.textColor(dyeColour), mix(main, WHITE, GHOST_LIGHTER_BY), false);
	}

	public static PopupColours ofToken(int rarityColour) {
		return new PopupColours(TOKEN_GOLD.main, rarityColour, TOKEN_GOLD.ghost, true);
	}

	public static PopupColours ofGizmo(int rarityColour) {
		return new PopupColours(GIZMO_GOLD, rarityColour, rarityColour, false);
	}

	public int shard(double brightness, double pale) {
		if (gold) return mix(SHARD_SHADE, mix(SHARD_GOLD, SHARD_HIGHLIGHT, pale), Easing.clamp(brightness));
		return ARGB.scaleRGB(mix(main, WHITE, pale), (float) Easing.clamp(brightness));
	}
}
