package com.destinedtowander.mixin.aberration.gamerules;

import com.destinedtowander.common.index.ModEffects;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
import net.minecraft.entity.ai.goal.StepAndDestroyBlockGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.world.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(StepAndDestroyBlockGoal.class)
public abstract class StepAndDestroyBlockGoalMixin extends MoveToTargetPosGoal {
    public StepAndDestroyBlockGoalMixin(PathAwareEntity mob, double speed, int range) {
        super(mob, speed, range);
    }

    @WrapOperation(method = "canStart", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/GameRules;getBoolean(Lnet/minecraft/world/GameRules$Key;)Z"))
    private boolean thothpedia$doMobGriefingWhenAberrated(GameRules instance, GameRules.Key<GameRules.BooleanRule> rule, Operation<Boolean> original) {
        return (mob.hasStatusEffect(ModEffects.ABERRATION)) || original.call(instance, rule);
    }
}
