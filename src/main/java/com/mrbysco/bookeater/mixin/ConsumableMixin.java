package com.mrbysco.bookeater.mixin;

import com.mrbysco.bookeater.util.BookHelper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Consumable.class)
public class ConsumableMixin {

	@Inject(method = "onConsume(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;", at = @At(
			value = "INVOKE",
			target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V",
			shift = At.Shift.AFTER,
			ordinal = 0))
	private void bookeater$onConsume(Level level, LivingEntity entity, ItemStack stack, CallbackInfoReturnable<ItemStack> cir) {
		if (stack.is(Items.ENCHANTED_BOOK)) {
			LivingEntity livingEntity = (LivingEntity) (Object) this;
			Consumable bookConsumable = BookHelper.getConsumable(stack, livingEntity);
			if (bookConsumable != null) {
				bookConsumable.onConsumeEffects().forEach(effect -> effect.apply(level, stack, entity));
			}
		}
	}
}
