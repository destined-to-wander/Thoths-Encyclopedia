package com.destinedtowander.mixin.godfall;

import com.destinedtowander.ThothsEncyclopedia;
import com.destinedtowander.common.index.ModItems;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import moriyashiine.enchancement.common.init.ModEnchantments;
import moriyashiine.enchancement.common.util.EnchancementUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.function.Predicate;

@Mixin(value = {PlayerEntity.class, HostileEntity.class}, priority = 1001)
public abstract class GodfallCrossbowMixin {
    @WrapMethod(method = "getProjectileType")
    private ItemStack thothpedia$godfallProjectile(ItemStack stack, Operation<ItemStack> original) {
        if (EnchancementUtil.hasEnchantment(ModEnchantments.BRIMSTONE, stack)) {
            Predicate<ItemStack> predicate =s -> s.isOf(ModItems.CATATHEIONE);
            ItemStack catatheione = RangedWeaponItem.getHeldProjectile(((LivingEntity)(Object) this), predicate);
            if (catatheione != null && !catatheione.isEmpty()) return catatheione;
        }
        return original.call(stack);
    }
}
