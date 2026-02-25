package com.mrbysco.bookeater.effect;

import com.mrbysco.bookeater.BookEater;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class DepthStriderEffect extends CustomEffect {
	private final Identifier attributeUUID = BookEater.modLoc("depth_strider");

	public DepthStriderEffect(int color) {
		super(MobEffectCategory.BENEFICIAL, color);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity livingEntity, int amplifier) {
		if (livingEntity.tickCount % 20 == 0) {
			AttributeMap attributeMap = livingEntity.getAttributes();
			AttributeInstance attributeinstance = attributeMap.getInstance(Attributes.MOVEMENT_SPEED);
			AttributeModifier attributeModifier = getSpeedModifier(livingEntity, amplifier);
			if (attributeinstance != null) {
				attributeinstance.removeModifier(attributeUUID);
				attributeinstance.addPermanentModifier(attributeModifier);
				return true;
			}
		}
		return false;
	}

	@Override
	public void removeAttributeModifiers(AttributeMap attributeMap) {
		super.removeAttributeModifiers(attributeMap);
		AttributeInstance attributeinstance = attributeMap.getInstance(Attributes.MOVEMENT_SPEED);
		if (attributeinstance != null && attributeinstance.hasModifier(attributeUUID)) {
			attributeinstance.removeModifier(attributeUUID);
		}
	}

	private AttributeModifier getSpeedModifier(LivingEntity livingEntity, int amplifier) {
		final Level level = livingEntity.level();
		int maxY = level.getSeaLevel();
		double playerY = livingEntity.getY();
		double value;
		if (playerY <= maxY) {
			int difference = (int) (maxY - playerY);
			if (playerY >= level.getMinY()) {
				value = difference * (0.00075 * (amplifier + 1));
			} else {
				value = 0.0D;
			}
		} else {
			value = 0.0D;
		}

		return new AttributeModifier(attributeUUID, Mth.clamp(value, 0, 0.1D), AttributeModifier.Operation.ADD_VALUE);
	}
}
