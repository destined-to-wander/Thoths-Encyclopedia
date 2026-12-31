package com.destinedtowander.mixin.aberration;

import com.destinedtowander.common.infrastructure.IAberratedSculkShrieker;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.SculkShriekerBlock;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SculkShriekerBlock.class)
public abstract class SculkShriekerBlockMixin implements IAberratedSculkShrieker {
    @Inject(method = "appendProperties", at = @At("HEAD"))
    private void addAberratedProperty(StateManager.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(ABERRATED);
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;with(Lnet/minecraft/state/property/Property;Ljava/lang/Comparable;)Ljava/lang/Object;", ordinal = 0))
    private Object thothpedia$defaultAberratedState(BlockState instance, Property property, Comparable comparable, Operation<Object> original) {
        return ((BlockState) original.call(instance, property, comparable)).with(ABERRATED, false);
    }
}
