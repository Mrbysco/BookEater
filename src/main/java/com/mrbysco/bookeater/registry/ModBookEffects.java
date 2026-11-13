package com.mrbysco.bookeater.registry;

import com.mrbysco.bookeater.BookEater;
import com.mrbysco.bookeater.api.BookData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;

@EventBusSubscriber
public class ModBookEffects {

	@SubscribeEvent
	public static void onNewRegistry(NewDatapackRegistryEvent event) {
		event.worldRegistry(BookData.REGISTRY_KEY,
				BookData.DIRECT_CODEC, BookData.DIRECT_CODEC);
		BookEater.LOGGER.info("Registered Book Effect Registry");
	}
}
