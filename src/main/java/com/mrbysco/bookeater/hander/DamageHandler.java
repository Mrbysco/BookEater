package com.mrbysco.bookeater.hander;

import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber
public class DamageHandler {
	/**
	 * Reduces damage based on resistance effects
	 */
	@SubscribeEvent
	public static void onDamage(LivingDamageEvent.Pre event) {
		LivingEntity livingEntity = event.getEntity();
		if (livingEntity != null && !livingEntity.getActiveEffects().isEmpty()) {
			final DamageSource damageSource = event.getSource();
			if (!damageSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
				int protection = 0;
				if (livingEntity.hasEffect(ModRegistry.BLAST_RESISTANCE) && damageSource.is(DamageTypeTags.IS_EXPLOSION)) {
					MobEffectInstance effectInstance = livingEntity.getEffect(ModRegistry.BLAST_RESISTANCE);
					if (effectInstance != null) {
						protection = (effectInstance.getAmplifier() + 1) * 2;
					}
				} else if (livingEntity.hasEffect(ModRegistry.PROJECTILE_RESISTANCE) && damageSource.is(DamageTypeTags.IS_PROJECTILE)) {
					MobEffectInstance effectInstance = livingEntity.getEffect(ModRegistry.PROJECTILE_RESISTANCE);
					if (effectInstance != null) {
						protection = (effectInstance.getAmplifier() + 1) * 2;
					}
				}

				if (protection > 0)
					event.setNewDamage(CombatRules.getDamageAfterMagicAbsorb(event.getOriginalDamage(), protection));
			}
		}
	}

	/**
	 * Increases damage based on custom effects
	 */
	@SubscribeEvent
	public static void onAttackEntity(LivingDamageEvent.Pre event) {
		final DamageSource damageSource = event.getSource();
		Entity attacking = damageSource.getDirectEntity();
		if (attacking instanceof LivingEntity attacker && !attacker.getActiveEffects().isEmpty()) {
			float damageAmount = event.getOriginalDamage();
			float newDamage = damageAmount;
			LivingEntity target = event.getEntity();
			if (attacker.hasEffect(ModRegistry.SMITE) && target.is(EntityTypeTags.UNDEAD)) {
				MobEffectInstance effectInstance = attacker.getEffect(ModRegistry.SMITE);
				if (effectInstance != null) {
					newDamage *= 1.0F + ((effectInstance.getAmplifier() + 1) * 0.125F);
				}
			}
			if (attacker.hasEffect(ModRegistry.BACKSTABBING) && !event.getEntity().hasLineOfSight(attacker)) {
				MobEffectInstance effectInstance = attacker.getEffect(ModRegistry.BACKSTABBING);
				newDamage *= 1.0F + ((effectInstance.getAmplifier() + 1) * 0.125F);
			}
			if (newDamage > damageAmount)
				event.setNewDamage(newDamage);
		}
	}

	/**
	 * Target the attacker
	 */
	@SubscribeEvent
	public static void onAttack(LivingDamageEvent.Pre event) {
		final LivingEntity attacked = event.getEntity();
		final DamageSource damageSource = event.getSource();
		Entity attacking = damageSource.getDirectEntity();
		if (attacking instanceof LivingEntity livingEntity && !livingEntity.getActiveEffects().isEmpty()) {
			if (attacked.hasEffect(ModRegistry.BLAZE_AURA)) {
				livingEntity.setRemainingFireTicks(20 * (5 + (attacked.getEffect(ModRegistry.BLAZE_AURA).getAmplifier())));
			}
		}
	}
}
