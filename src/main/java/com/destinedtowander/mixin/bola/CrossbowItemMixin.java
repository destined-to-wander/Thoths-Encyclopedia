package com.destinedtowander.mixin.bola;

import com.destinedtowander.common.entities.BolaEntity;
import com.destinedtowander.common.index.ModItems;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.Predicate;

@Mixin(CrossbowItem.class)
public abstract class CrossbowItemMixin {
    @WrapMethod(method = "getHeldProjectiles")
    private Predicate<ItemStack> allowLoadingBola(Operation<Predicate<ItemStack>> original) {
        return original.call().or(s -> s.isOf(ModItems.BOLA));
    }

    @WrapOperation(method = "shoot", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isOf(Lnet/minecraft/item/Item;)Z"))
    private static boolean allowShootingBola(ItemStack instance, Item item, Operation<Boolean> original) {
        return original.call(instance, item) || instance.isOf(ModItems.BOLA);
    }

    @ModifyVariable(method = "shoot", at = @At("STORE"), ordinal = 0)
    private static ProjectileEntity shootBola(ProjectileEntity projectileEntity, @Local(argsOnly = true) World world, @Local(argsOnly = true) LivingEntity shooter, @Local(argsOnly = true, ordinal = 1) ItemStack projectile) {
        ProjectileEntity shotProjectile = projectileEntity;
        if (projectile.isOf(ModItems.BOLA)) shotProjectile = new BolaEntity(world, shooter, shooter.getX(), shooter.getEyeY() - (double)0.15f, shooter.getZ(), projectile);
        return shotProjectile;
    }

}
