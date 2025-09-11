package com.mrbysco.bookeater.util;

import com.mrbysco.bookeater.api.BookData;
import com.mrbysco.bookeater.data.BookEffectManager;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class BookHelper {
	public static Consumable getConsumable(ItemStack stack, @Nullable LivingEntity entity) {
		Consumable consumable = stack.get(DataComponents.CONSUMABLE);
		if (consumable != null) {
			Consumable.Builder bookBuilder = (Consumable.builder());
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
						bookBuilder.onConsume(
								new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(effect, data.effectDuration()), 1.0F)
						);
					}
				}
			}
			consumable = bookBuilder.build();
		}
		return consumable;
	}
}
