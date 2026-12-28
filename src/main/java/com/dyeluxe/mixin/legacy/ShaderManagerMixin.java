//? if <26.3 {
/*package com.dyeluxe.mixin.legacy;

import com.dyeluxe.render.OptionalPipelines;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ShaderManager.class)
abstract class ShaderManagerMixin {
	@Inject(method = "apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
			at = @At("TAIL"))
	private void dyeluxe$compileOptional(ShaderManager.Configs configs, ResourceManager resources, ProfilerFiller profiler, CallbackInfo callback) {
		OptionalPipelines.compile(((ShaderManager) (Object) this)::getShader);
	}
}
*///?}
