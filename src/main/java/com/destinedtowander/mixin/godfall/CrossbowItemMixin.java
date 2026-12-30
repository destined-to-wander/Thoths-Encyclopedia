package com.destinedtowander.mixin.godfall;

import com.destinedtowander.common.entities.CatatheioneEntity;
import com.destinedtowander.common.index.ModItems;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import moriyashiine.enchancement.common.init.ModDamageTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = CrossbowItem.class, priority = 1001)
public class CrossbowItemMixin {
    @Shadow
    public static int getPullTime(ItemStack stack) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Unique
    private static int damage = -1;

    @WrapOperation(method = "shoot", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/CrossbowItem;createArrow(Lnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/entity/projectile/PersistentProjectileEntity;"))
    private static PersistentProjectileEntity thothpedia$catatheiosis(World world, LivingEntity shooter, ItemStack crossbow, ItemStack projectile, Operation<PersistentProjectileEntity> original, @Local(argsOnly = true, ordinal = 3)float simulated) {
        if (projectile.isOf(ModItems.CATATHEIONE)) {
            boolean damageModified = false;
            NbtCompound subNbt = crossbow.getSubNbt("enchancement");
            damage = subNbt.getInt("BrimstoneDamage");
            if (simulated != 0.0F) {
                damageModified = true;
                damage /= 2;
            }

            subNbt.remove("BrimstoneDamage");
            shooter.damage(ModDamageTypes.create(world, ModDamageTypes.LIFE_DRAIN), shooter.getMaxHealth() * ((float)damage / 20.0F));
            CatatheioneEntity catatheione = new CatatheioneEntity(world, shooter);
            catatheione.getDataTracker().set(CatatheioneEntity.FORCED_PITCH, shooter.getPitch());
            catatheione.getDataTracker().set(CatatheioneEntity.FORCED_YAW, shooter.getHeadYaw() + simulated / 2.0F);
            if (damageModified) damage *= 2;
            else if (shooter instanceof PlayerEntity player) player.getItemCooldownManager().set(crossbow.getItem(), (int)((float)getPullTime(crossbow) * ((float)damage / 12.0F)));

            return catatheione;
        } else return original.call(world, shooter, crossbow, projectile);
    }
}
