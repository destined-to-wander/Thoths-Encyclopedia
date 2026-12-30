package com.destinedtowander.mixin.godfall;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.BrewingRecipeRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

@Mixin(BrewingRecipeRegistry.class)
public class BrewingRecipeRegistryMixin {
    @WrapOperation(method = "hasRecipe", at = @At(value = "INVOKE", target = "Ljava/util/function/Predicate;test(Ljava/lang/Object;)Z"))
    private static boolean thothpedia$allowBrewingGlowstone(Predicate<ItemStack> instance, Object t, Operation<Boolean> original) {
        return original.call(instance, t) || ((ItemStack)t).isOf(Items.GLOWSTONE_DUST);
    }
}
