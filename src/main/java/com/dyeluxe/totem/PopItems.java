package com.dyeluxe.totem;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;

public final class PopItems {
	static final float PAIR_SIZE = 0.75f;
	static final float PAIR_APART = 0.32f * (PAIR_SIZE + 0.08f);

	private static final Matrix4f SIDEWAYS = new Matrix4f();

	private PopItems() {}

	public static void draw(VanillaPop pop, PoseStack pose) {
		PopMode mode = pop.isActive() ? TotemPop.mode() : PopMode.NONE;
		switch (mode) {
			case NONE -> pop.draw(pose);
			case SMALL -> drawRow(pop, pose);
			case DOUBLED -> drawPair(pop, pose);
			case DELETED -> {
				if (TotemCurve.pastPeak(pop.ticks(), pop.partial())) TotemPop.shatter(pop.offX(), pop.offY());
				else drawPair(pop, pose);
			}
		}
	}

	private static void drawPair(VanillaPop pop, PoseStack pose) {
		float sideways = PAIR_APART / TotemCurve.depthAt(pop.ticks(), pop.partial());
		drawMoved(pop, pose, sideways, PAIR_SIZE);
		drawMoved(pop, pose, -sideways, PAIR_SIZE);
	}

	private static void drawRow(VanillaPop pop, PoseStack pose) {
		ItemRow row = TotemPop.row();
		boolean broken = row.anyDeleted() && TotemCurve.pastPeak(pop.ticks(), pop.partial());
		if (broken) TotemPop.breakItems(pop.offX(), pop.offY());
		float shrink = row.shrink(TotemView.aspect(Minecraft.getInstance()));
		float depth = TotemCurve.depthAt(pop.ticks(), pop.partial());
		try {
			for (ItemRow.Spot spot : row.spots()) {
				if (broken && spot.deleted()) continue;
				float size = pop.swapItem(spot.stack());
				float sideways = -ItemRow.shift(spot.middle(), shrink) / depth;
				drawMoved(pop, pose, sideways, shrink * size);
			}
		} finally {
			pop.restoreItem();
		}
	}

	private static void drawMoved(VanillaPop pop, PoseStack pose, float sideways, float size) {
		pose.pushPose();
		pose.last().pose().mul(SIDEWAYS.identity().m20(sideways));
		pose.scale(size, size, 1);
		pop.draw(pose);
		pose.popPose();
	}
}
