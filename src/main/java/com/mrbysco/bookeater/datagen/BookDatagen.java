package com.mrbysco.bookeater.datagen;

import com.mrbysco.bookeater.datagen.client.BookLanguageProvider;
import com.mrbysco.bookeater.datagen.client.BookModelProvider;
import com.mrbysco.bookeater.datagen.server.BookDataProvider;
import com.mrbysco.bookeater.datagen.server.MobEffectTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class BookDatagen {

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();

		generator.addProvider(true, new BookDataProvider(packOutput, registries));
		generator.addProvider(true, new MobEffectTagProvider(packOutput, registries));

		generator.addProvider(true, new BookModelProvider(packOutput));
		generator.addProvider(true, new BookLanguageProvider(packOutput));

	}
}
