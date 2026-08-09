package com.mrbysco.bookeater.hander;

import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;

@EventBusSubscriber
public class MendingHandler {

	@SubscribeEvent
	public static void onPickupXP(PlayerXpEvent.PickupXp event) {
		Player player = event.getEntity();
		if (player != null && !player.getActiveEffects().isEmpty()) {
			ExperienceOrb orb = event.getOrb();
			if (player.hasEffect(ModRegistry.LIFE_MENDING)) {
				orb.setValue(applyLifeMending(player, orb.getValue()));
			}
		}
	}

	private static int applyLifeMending(Player player, int value) {
		int missingHealth = (int) (player.getMaxHealth() - player.getHealth());
		int i = Math.min(value * 2, missingHealth);
		player.setHealth(player.getHealth() + (missingHealth - i));
		int j = value - i / 2;
		return j > 0 ? applyLifeMending(player, j) : 0;
	}

}
