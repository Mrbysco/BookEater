package com.mrbysco.bookeater.hander;

import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;

@EventBusSubscriber
public class TargetHandler {

	@SubscribeEvent
	public static void onKnockBack(LivingChangeTargetEvent event) {
		LivingEntity livingEntity = event.getEntity();
		if (!livingEntity.is(EntityTypeTags.ARTHROPOD)) return;

		if (event.getNewAboutToBeSetTarget() != null && event.getNewAboutToBeSetTarget().hasEffect(ModRegistry.BANE_OF_ARTHROPODS)) {
			event.setNewAboutToBeSetTarget(null);
		}
	}
}
