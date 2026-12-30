package com.destinedtowander.common.items.hunter.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.nbt.NbtCompound;
import org.jetbrains.annotations.Nullable;

public interface IBolaEffect {
    String getName();
    NbtCompound writeToNbt();
    void apply(@Nullable Entity owner, ProjectileEntity projectile, LivingEntity hitEntity);
}
