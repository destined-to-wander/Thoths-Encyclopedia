package com.destinedtowander.common.entities;

import com.destinedtowander.common.index.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class PlayerChargeEntity extends TntEntity {

    public PlayerChargeEntity(World world, double x, double y, double z, @Nullable LivingEntity igniter) {
        this(ModEntities.PLAYER_CHARGE, world);
        this.setPosition(x, y, z);
        double d = world.random.nextDouble() * 6.2831854820251465;
        this.setVelocity(-Math.sin(d) * 0.02, 0.2f, -Math.cos(d) * 0.02);
        this.setFuse(80);
        this.prevX = x;
        this.prevY = y;
        this.prevZ = z;
        this.causingEntity = igniter;
    }

    public PlayerChargeEntity(EntityType<PlayerChargeEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void explode() {
        this.getWorld().createExplosion(this, this.getX(), this.getBodyY(0.0625F), this.getZ(), 4.0F, World.ExplosionSourceType.NONE);
    }
}
