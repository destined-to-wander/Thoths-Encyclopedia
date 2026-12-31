package com.destinedtowander.mixin.aberration.gamerules;

import com.destinedtowander.common.index.ModEffects;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.CropBlock;
import net.minecraft.block.PitcherCropBlock;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.block.BuddingBushBlock;

@Mixin({CropBlock.class, BuddingBushBlock.class, PitcherCropBlock.class, PowderSnowBlock.class})
public class AberratedMobGriefingMixin {
    @WrapOperation(method = "onEntityCollision", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/GameRules;getBoolean(Lnet/minecraft/world/GameRules$Key;)Z"))
    private boolean thothpedia$doMobGriefingWhenAberrated(GameRules instance, GameRules.Key<GameRules.BooleanRule> rule, Operation<Boolean> original, @Local(argsOnly = true) Entity entity) {
        return (entity instanceof LivingEntity livingEntity && livingEntity.hasStatusEffect(ModEffects.ABERRATION)) || original.call(instance, rule);
    }
}
