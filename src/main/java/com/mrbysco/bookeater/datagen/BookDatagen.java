package com.mrbysco.bookeater.datagen;

import com.mrbysco.bookeater.datagen.client.BookLanguageProvider;
import com.mrbysco.bookeater.datagen.client.BookModelProvider;
import com.mrbysco.bookeater.datagen.server.BookDataProvider;
import com.mrbysco.bookeater.datagen.server.MobEffectTagProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber
public class BookDatagen {

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(BookDataProvider::new);
		event.createProvider(MobEffectTagProvider::new);

		event.createProvider(BookModelProvider::new);
		event.createProvider(BookLanguageProvider::new);

	}
}
