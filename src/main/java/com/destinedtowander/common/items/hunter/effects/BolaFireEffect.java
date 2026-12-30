package com.destinedtowander.common.items.hunter.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.nbt.NbtCompound;
import org.jetbrains.annotations.Nullable;

public record BolaFireEffect(int duration) implements IBolaEffect {
    @Override
    public String getName() {
        return "Flaming";
    }

    @Override
    public NbtCompound writeToNbt() {
        NbtCompound compound = new NbtCompound();
        compound.putString("Name",getName());
        compound.putInt("Duration", duration);
        return null;
    }

    @Override
    public void apply(@Nullable Entity owner, ProjectileEntity projectile, LivingEntity hitEntity) {
        int fireTicks = hitEntity.getFireTicks();
        hitEntity.setOnFireFor(duration);
        hitEntity.setFireTicks(fireTicks + hitEntity.getFireTicks());
    }
}
