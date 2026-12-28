package com.dyeluxe.mixin;

import com.dyeluxe.badge.NameBadges;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderer.class)
abstract class EntityRendererMixin {
	@ModifyReturnValue(method = "getNameTag", at = @At("RETURN"))
	private Component dyeluxe$addBadge(Component nametag, Entity entity) {
		return NameBadges.onNametag(entity, nametag);
	}
}
