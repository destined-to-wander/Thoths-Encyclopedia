package com.destinedtowander.mixin.aberration;

import com.destinedtowander.common.index.ModEffects;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.world.GameRules;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({EndermanEntity.PickUpBlockGoal.class, EndermanEntity.PlaceBlockGoal.class})
public class EndermanBlockGoalMixin {
    @Final
    @Shadow(remap = false)
    private EndermanEntity enderman;

    @WrapOperation(method = "canStart", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/GameRules;getBoolean(Lnet/minecraft/world/GameRules$Key;)Z"))
    private boolean thothpedia$doMobGriefingWhenAberrated(GameRules instance, GameRules.Key<GameRules.BooleanRule> rule, Operation<Boolean> original) {
        return (enderman.hasStatusEffect(ModEffects.ABERRATION)) || original.call(instance, rule);
    }
}
