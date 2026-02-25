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
import net.neoforged.neoforge.common.NeoForgeMod;

public class AquaAffinityEffect extends CustomEffect {
	private final Identifier digUUID = BookEater.modLoc("aqua_affinity");
	private final AttributeModifier digModifier = new AttributeModifier(digUUID,
			5F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private boolean inWater = false;
	private boolean changed = false;

	public AquaAffinityEffect(int color) {
		super(MobEffectCategory.BENEFICIAL, color);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity livingEntity, int amplifier) {
		AttributeMap attributeMap = livingEntity.getAttributes();
		AttributeInstance attributeinstance = attributeMap.getInstance(Attributes.ATTACK_SPEED);

		if (livingEntity.getAttribute(Attributes.SUBMERGED_MINING_SPEED).getValue() <= 0.2) {
			if (livingEntity.isEyeInFluidType(NeoForgeMod.WATER_TYPE.value())) {
				if (inWater != true) {
					changed = true;
					inWater = true;
				}
			} else {
				if (inWater != false) {
					changed = true;
					inWater = false;
				}
			}

			if (changed) {
				if (attributeinstance != null) {
					attributeinstance.removeModifier(digUUID);
					attributeinstance.addPermanentModifier(digModifier);
				}
			}
		} else {
			if (attributeinstance != null && attributeinstance.hasModifier(digUUID)) {
				attributeinstance.removeModifier(digUUID);
			}
		}
		return true;
	}

	@Override
	public void removeAttributeModifiers(AttributeMap attributeMap) {
		super.removeAttributeModifiers(attributeMap);
		AttributeInstance attributeinstance = attributeMap.getInstance(Attributes.ATTACK_SPEED);
		if (attributeinstance != null && attributeinstance.hasModifier(digUUID)) {
			attributeinstance.removeModifier(digUUID);
		}
	}
}
