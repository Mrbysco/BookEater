package com.mrbysco.bookeater.hander;

import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;

@EventBusSubscriber(Dist.CLIENT)
public class SneakHandler {

	@SubscribeEvent
	public static void onMovementUpdate(MovementInputUpdateEvent event) {
		Player player = event.getEntity();
		if (player.hasEffect(ModRegistry.SHIFTING)) {
			Input input = event.getInput().keyPresses;
			event.getInput().keyPresses = new Input(input.forward(), input.backward(), input.left(), input.right(), input.jump(), true, input.sprint());
		}
	}
}
