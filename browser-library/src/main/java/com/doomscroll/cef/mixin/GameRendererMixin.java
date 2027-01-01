package com.doomscroll.cef.mixin;

import com.doomscroll.cef.impl.CefRuntime;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Shows the newest picture of the stream. The browser itself runs on its own thread, see CefRuntime. */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
	@Inject(method = "render", at = @At("HEAD"))
	private void mcefcodec$draw(DeltaTracker deltaTracker, boolean renderLevel, CallbackInfo ci) {
		CefRuntime.drawNewest();
	}
}
