package com.mrbysco.bookeater.effect;

import com.mrbysco.bookeater.BookEater;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class DrizzleEffect extends CustomEffect {
	private final Identifier attributeUUID = BookEater.modLoc("drizzle");

	private boolean isWet = false;
	private boolean changed = false;

	public DrizzleEffect(int color) {
		super(MobEffectCategory.BENEFICIAL, color);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity livingEntity, int amplifier) {
		AttributeMap attributeMap = livingEntity.getAttributes();
		AttributeInstance attributeinstance = attributeMap.getInstance(Attributes.MOVEMENT_SPEED);
		AttributeModifier attributeModifier = getSpeedModifier(amplifier);
		if (livingEntity.getAttribute(Attributes.SUBMERGED_MINING_SPEED).getValue() <= 0.2) {
			if (livingEntity.isInWaterOrRain()) {
				if (isWet != true) {
					changed = true;
					isWet = true;
				}
			} else {
				if (isWet != false) {
					changed = true;
					isWet = false;
				}
			}

			if (changed) {
				if (attributeinstance != null) {
					attributeinstance.removeModifier(attributeUUID);
					attributeinstance.addPermanentModifier(attributeModifier);
				}
			}
		} else {
			if (attributeinstance != null && attributeinstance.hasModifier(attributeUUID)) {
				attributeinstance.removeModifier(attributeUUID);
			}
		}
		return changed;
	}

	@Override
	public void removeAttributeModifiers(AttributeMap attributeMap) {
		super.removeAttributeModifiers(attributeMap);
		AttributeInstance attributeinstance = attributeMap.getInstance(Attributes.MOVEMENT_SPEED);
		if (attributeinstance != null && attributeinstance.hasModifier(attributeUUID)) {
			attributeinstance.removeModifier(attributeUUID);
		}
	}

	private AttributeModifier getSpeedModifier(int amplifier) {
		return new AttributeModifier(attributeUUID,(double) 0.2F + (0.025F * amplifier), AttributeModifier.Operation.ADD_VALUE);
	}
}
