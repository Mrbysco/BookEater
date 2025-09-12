package com.mrbysco.bookeater.datagen.server;

import com.mrbysco.bookeater.BookEater;
import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;

import java.util.concurrent.CompletableFuture;

public class MobEffectTagProvider extends IntrinsicHolderTagsProvider<MobEffect> {
	public MobEffectTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(packOutput, Registries.MOB_EFFECT, lookupProvider, effect ->
				BuiltInRegistries.MOB_EFFECT.getResourceKey(effect).orElseThrow(), BookEater.MOD_ID);
	}

	public static final TagKey<MobEffect> PROJECTILE_PROTECTION = create(modLoc("projectile_protection"));
	public static final TagKey<MobEffect> KNOCKBACK = create(modLoc("knockback"));

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(PROJECTILE_PROTECTION).add(ModRegistry.PROJECTILE_REPELLENT.get(), ModRegistry.PROJECTILE_RESISTANCE.get());
		this.tag(KNOCKBACK).add(ModRegistry.KNOCKING.get(), ModRegistry.BOUNCY.get());
	}

	private static TagKey<MobEffect> create(ResourceLocation id) {
		return TagKey.create(Registries.MOB_EFFECT, id);
	}

	private static ResourceLocation modLoc(String path) {
		return BookEater.modLoc(path);
	}
}
