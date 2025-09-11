package com.mrbysco.bookeater.mixin;

import com.mrbysco.bookeater.registry.ModFoods;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Item.class)
public class EnchantedBookMixin {
	@Inject(method = "<init>(Lnet/minecraft/world/item/Item$Properties;)V", at = @At(value = "TAIL"))
	private void bookeater$setFood(Item.Properties properties, CallbackInfo ci) {
		Item item = (Item) (Object) this;
		if (item == Items.ENCHANTED_BOOK) {
			properties.food(ModFoods.BOOK);
		}
	}
}
