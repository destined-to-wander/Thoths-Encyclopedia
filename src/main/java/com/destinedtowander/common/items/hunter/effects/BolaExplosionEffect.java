package com.destinedtowander.common.items.hunter.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public record BolaExplosionEffect(int power, boolean breakBlocks) implements IBolaEffect {
    @Override
    public String getName() {
        return "Explosion";
    }

    @Override
    public NbtCompound writeToNbt() {
        return null;
    }

    @Override
    public void apply(@Nullable Entity owner, ProjectileEntity projectile, LivingEntity hitEntity) {
        World world = hitEntity.getWorld();
        if (world.isClient()) return;

        double d = Math.sqrt(power);
        if (d > 5.0) d = 5.0;
        world.createExplosion(projectile, null, null, hitEntity.getPos(), (float)(4.0 + 1.5 * d), false, breakBlocks ? World.ExplosionSourceType.TNT : World.ExplosionSourceType.NONE);
    }
}
