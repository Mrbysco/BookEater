package com.mrbysco.bookeater.mixin;

import com.mrbysco.bookeater.util.BookHelper;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

	@Inject(method = "eat(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;", at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;getFoodProperties(Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/food/FoodProperties;",
			shift = At.Shift.BEFORE,
			ordinal = 0), cancellable = true)
	private void bookeater$eat(Level level, ItemStack food, CallbackInfoReturnable<ItemStack> cir) {
		if (food.getItem() instanceof EnchantedBookItem) {
			LivingEntity livingEntity = (LivingEntity) (Object) this;
			FoodProperties foodProperties = BookHelper.getActualProperties(food, livingEntity);
			if (foodProperties != null) {
				for (FoodProperties.PossibleEffect possibleEffect : foodProperties.effects()) {
					if (!level.isClientSide && level.random.nextFloat() < possibleEffect.probability()) {
						livingEntity.addEffect(new MobEffectInstance(possibleEffect.effect()));
					}
				}
				cir.cancel();
			}
		}
	}
}
