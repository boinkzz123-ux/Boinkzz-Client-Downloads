package com.doomscroll.cef;

import com.doomscroll.cef.impl.CefRuntime;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

public class McefCodecClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Boinkzz Client: nothing is downloaded or started here. That happens the first time someone watches a stream.
		ClientLifecycleEvents.CLIENT_STOPPING.register(mc -> {
			CefRuntime.shutdown();
		});
		Runtime.getRuntime().addShutdownHook(new Thread(CefRuntime::shutdown, "mcef-codec-shutdown"));
	}
}
