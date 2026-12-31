package com.destinedtowander.mixin.aberration.gamerules;

import com.destinedtowander.common.index.ModEffects;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.ai.brain.task.FarmerVillagerTask;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.world.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FarmerVillagerTask.class)
public class FarmerVillagerTaskMixin {
    @WrapOperation(method = "shouldRun", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/GameRules;getBoolean(Lnet/minecraft/world/GameRules$Key;)Z"))
    private boolean thothpedia$doMobGriefingWhenAberrated(GameRules instance, GameRules.Key<GameRules.BooleanRule> rule, Operation<Boolean> original, @Local(argsOnly = true) VillagerEntity entity) {
        return (entity.hasStatusEffect(ModEffects.ABERRATION)) || original.call(instance, rule);
    }
}
