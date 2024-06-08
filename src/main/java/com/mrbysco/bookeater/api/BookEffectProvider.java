package com.mrbysco.bookeater.api;

import com.google.common.collect.ImmutableList;
import com.mrbysco.bookeater.BookEater;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.WithConditions;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public abstract class BookEffectProvider implements DataProvider {
	private final CompletableFuture<HolderLookup.Provider> registries;
	private final PackOutput output;
	private final String modid;
	private final Map<String, WithConditions<BookData>> toSerialize = new HashMap<>();

	public BookEffectProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries, String modid) {
		this.output = packOutput;
		this.registries = registries;
		this.modid = modid;
	}

	@Override
	public final CompletableFuture<?> run(CachedOutput cache) {
		return this.registries.thenCompose(registries -> this.run(cache, registries));
	}

	public CompletableFuture<?> run(CachedOutput cache, HolderLookup.Provider registries) {
		start();

		ImmutableList.Builder<CompletableFuture<?>> futuresBuilder = new ImmutableList.Builder<>();

		Path path = this.output.getOutputFolder(PackOutput.Target.DATA_PACK).resolve(this.modid).resolve(BookEater.MOD_ID).resolve("book_effects");
		toSerialize.forEach((name, modifier) -> {
			Path modifierPath = path.resolve(name + ".json");
			futuresBuilder.add(DataProvider.saveStable(cache, registries, BookData.CONDITIONAL_CODEC, Optional.of(modifier), modifierPath));
		});


		return CompletableFuture.allOf(futuresBuilder.build().toArray(CompletableFuture[]::new));
	}

	protected abstract void start();

	public <T extends BookData> void addEffect(String path, T instance, List<ICondition> conditions) {
		this.toSerialize.put(path, new WithConditions<>(conditions, instance));
	}

	public <T extends BookData> void addEffect(String path, T instance, ICondition... conditions) {
		addEffect(path, instance, Arrays.asList(conditions));
	}

	@Override
	public String getName() {
		return "Book Effects : " + modid;
	}
}
