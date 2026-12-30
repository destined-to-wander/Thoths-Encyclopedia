package com.destinedtowander.common.items.hunter.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.nbt.NbtCompound;
import org.jetbrains.annotations.Nullable;

public record BolaFreezingEffect(int duration) implements IBolaEffect{
    @Override
    public String getName() {
        return "Freezing";
    }

    @Override
    public NbtCompound writeToNbt() {
        return null;
    }

    @Override
    public void apply(@Nullable Entity owner, ProjectileEntity projectile, LivingEntity hitEntity) {
        int existingDuration = hitEntity.getFrozenTicks();
        hitEntity.setFrozenTicks(duration + existingDuration);
    }
}
