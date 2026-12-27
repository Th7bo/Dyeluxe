package com.dyeluxe.pirate.layer;

import com.dyeluxe.pirate.text.BigText;
import com.dyeluxe.pirate.timeline.TitleMotion;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.Locale;

final class GhostLayer {
	private static final double TOP = 195;
	private static final double HEIGHT = 129.5;
	private static final double BRIGHTNESS = .62;

	private final BigText name;

	GhostLayer(String name) {
		this.name = BigText.boldWithoutShadow(name.toUpperCase(Locale.ROOT));
	}

	void draw(GuiGraphicsExtractor graphics, PopupFrame frame) {
		if (!TitleMotion.hasGhost(frame.ghostTime)) return;
		double opacity = BRIGHTNESS * frame.fade * TitleMotion.ghostOpacity(frame.ghostTime);
		name.draw(graphics, TitleMotion.ghostFromMiddle(frame.ghostTime), TOP, HEIGHT, frame.colours.ghost(), opacity);
	}
}
