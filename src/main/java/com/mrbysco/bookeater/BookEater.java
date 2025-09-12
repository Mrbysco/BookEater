package com.mrbysco.bookeater;

import com.mojang.logging.LogUtils;
import com.mrbysco.bookeater.hander.DamageHandler;
import com.mrbysco.bookeater.hander.DimensionHandler;
import com.mrbysco.bookeater.hander.KnockHandler;
import com.mrbysco.bookeater.hander.MendingHandler;
import com.mrbysco.bookeater.hander.SneakHandler;
import com.mrbysco.bookeater.hander.TargetHandler;
import com.mrbysco.bookeater.hander.WackerHandler;
import com.mrbysco.bookeater.registry.ModBookEffects;
import com.mrbysco.bookeater.registry.ModFoods;
import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import org.slf4j.Logger;

@Mod(BookEater.MOD_ID)
public class BookEater {
	public static final String MOD_ID = "bookeater";
	public static final Logger LOGGER = LogUtils.getLogger();

	public BookEater(IEventBus eventBus, Dist dist) {
		ModRegistry.BLOCKS.register(eventBus);
		ModRegistry.BLOCK_ENTITY_TYPES.register(eventBus);
		ModRegistry.ITEMS.register(eventBus);
		ModRegistry.MOB_EFFECTS.register(eventBus);

		NeoForge.EVENT_BUS.register(new DamageHandler());
		NeoForge.EVENT_BUS.register(new DimensionHandler());
		NeoForge.EVENT_BUS.register(new KnockHandler());
		NeoForge.EVENT_BUS.register(new MendingHandler());
		NeoForge.EVENT_BUS.register(new TargetHandler());
		NeoForge.EVENT_BUS.register(new WackerHandler());

		eventBus.addListener(ModBookEffects::onNewRegistry);
		eventBus.addListener(this::modifyComponents);

		if (dist.isClient()) {
			NeoForge.EVENT_BUS.register(new SneakHandler());
		}
	}

	private void modifyComponents(ModifyDefaultComponentsEvent event) {
		event.modify(Items.ENCHANTED_BOOK, component -> component
				.set(DataComponents.FOOD, ModFoods.BOOK)
				.set(DataComponents.CONSUMABLE, Consumable.builder().build()));
	}

	public static ResourceLocation modLoc(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
