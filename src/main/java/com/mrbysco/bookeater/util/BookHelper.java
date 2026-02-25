package com.mrbysco.bookeater.util;

import com.mrbysco.bookeater.BookEater;
import com.mrbysco.bookeater.api.BookData;
import com.mrbysco.bookeater.data.BookEffectManager;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;

public class BookHelper {
	public static void applyBookEffects(ItemStack stack, LivingEntity entity) {
		List<BookData> bookDataList = BookEffectManager.dataFromBook(stack);
		if (bookDataList != null && entity != null) {
			for (BookData data : bookDataList) {
				Holder<MobEffect> effect;
				if (data.useEffectTag()) {
					TagKey<MobEffect> effectTagKey = TagKey.create(Registries.MOB_EFFECT, data.effectID());
					Optional<HolderSet.Named<MobEffect>> optionalHolder = BuiltInRegistries.MOB_EFFECT.get(effectTagKey);
					if (optionalHolder.isPresent() && optionalHolder.get().size() > 0) {
						effect = optionalHolder.get().getRandomElement(entity.getRandom()).orElse(null);
					} else {
						effect = null;
					}
				} else {
					Optional<Holder.Reference<MobEffect>> effectOptional = BuiltInRegistries.MOB_EFFECT.get(data.effectID());
					effect = effectOptional.orElse(null);
				}
				if (effect != null) {
					entity.addEffect(new MobEffectInstance(effect, data.effectDuration()));
					BookEater.LOGGER.info("ADDED EFFECT: {} for {} ticks", effect.unwrapKey().orElseThrow().identifier(), data.effectDuration());
				}
			}
		}
	}
}
