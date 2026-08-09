package com.mrbysco.bookeater;

import com.mojang.logging.LogUtils;
import com.mrbysco.bookeater.registry.ModFoods;
import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import org.slf4j.Logger;

@Mod(BookEater.MOD_ID)
public class BookEater {
	public static final String MOD_ID = "bookeater";
	public static final Logger LOGGER = LogUtils.getLogger();

	public BookEater(IEventBus eventBus) {
		ModRegistry.BLOCKS.register(eventBus);
		ModRegistry.BLOCK_ENTITY_TYPES.register(eventBus);
		ModRegistry.ITEMS.register(eventBus);
		ModRegistry.MOB_EFFECTS.register(eventBus);

		eventBus.addListener(this::modifyComponents);
	}

	private void modifyComponents(ModifyDefaultComponentsEvent event) {
		event.modify(Items.ENCHANTED_BOOK, (component, provider, item) -> component
				.set(DataComponents.FOOD, ModFoods.BOOK)
				.set(DataComponents.CONSUMABLE, Consumable.builder().build()));
	}

	public static Identifier modLoc(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
