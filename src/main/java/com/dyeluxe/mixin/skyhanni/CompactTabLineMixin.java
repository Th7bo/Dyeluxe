package com.dyeluxe.mixin.skyhanni;

import com.dyeluxe.badge.NameBadges;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "at.hannibal2.skyhanni.features.misc.compacttablist.TabLine")
abstract class CompactTabLineMixin {
	private static final String TAB_LINE = "Lat/hannibal2/skyhanni/features/misc/compacttablist/TabLine;";
	private static final String IS_TEXT = ":Lnet/minecraft/network/chat/Component;";

	@ModifyReturnValue(method = {"getComponent", "getCustomName"}, at = @At("RETURN"))
	private Component dyeluxe$addBadge(Component line) {
		return dyeluxe$withBadge(line);
	}

	@ModifyExpressionValue(method = "getWidth", at = {
			@At(value = "FIELD", target = TAB_LINE + "component" + IS_TEXT),
			@At(value = "FIELD", target = TAB_LINE + "customName" + IS_TEXT)})
	private Component dyeluxe$makeRoomForBadge(Component line) {
		return dyeluxe$withBadge(line);
	}

	private static Component dyeluxe$withBadge(Component line) {
		return line == null ? null : NameBadges.inTabList(line);
	}
}
