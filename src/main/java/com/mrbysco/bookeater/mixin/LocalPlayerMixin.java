package com.mrbysco.bookeater.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
	@ModifyExpressionValue(method = "modifyInput(Lnet/minecraft/world/phys/Vec2;)Lnet/minecraft/world/phys/Vec2;",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/player/LocalPlayer;getAttributeValue(Lnet/minecraft/core/Holder;)D"
			)
	)
	private double bookeater$aiStep(double original) {
		LocalPlayer localPlayer = (LocalPlayer) (Object) this;
		if (localPlayer.hasEffect(ModRegistry.SHIFTING)) {
			MobEffectInstance effectInstance = localPlayer.getEffect(ModRegistry.SHIFTING);
			if (effectInstance != null) {
				return Mth.clamp(original + ((effectInstance.getAmplifier() + 1) * 0.15F), 0.0F, 1.0F);
			}
		}
		return original;
	}
}
