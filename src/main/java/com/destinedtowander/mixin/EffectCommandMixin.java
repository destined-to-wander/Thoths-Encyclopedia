package com.destinedtowander.mixin;

import com.destinedtowander.common.Infrastructure.ILivingEntityIncurable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.command.EffectCommand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EffectCommand.class)
public class EffectCommandMixin {
    @WrapOperation(method = "executeClear(Lnet/minecraft/server/command/ServerCommandSource;Ljava/util/Collection;)I", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;clearStatusEffects()Z"))
    private static boolean alwaysClearCommand(LivingEntity instance, Operation<Boolean> original) {
        ((ILivingEntityIncurable) instance).thothpedia$setCommand(true);
        return original.call(instance);
    }
}
