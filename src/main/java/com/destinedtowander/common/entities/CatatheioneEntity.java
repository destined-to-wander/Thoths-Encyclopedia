package com.destinedtowander.common.entities;

import com.destinedtowander.common.index.ModEffects;
import com.destinedtowander.common.index.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Ownable;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.joml.Vector3f;

import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class CatatheioneEntity extends PersistentProjectileEntity {
    public static final TrackedData<Float> FORCED_PITCH;
    public static final TrackedData<Float> FORCED_YAW;
    private static final DustParticleEffect PARTICLE;
    public float maxY = 0.0F;
    public int ticksExisted = 0;
    private final Set<Entity> hitEntities = new HashSet();

    public CatatheioneEntity(EntityType<? extends PersistentProjectileEntity> entityType, World world) {
        super(entityType, world);
        this.ignoreCameraFrustum = true;
    }

    public CatatheioneEntity(World world, LivingEntity owner) {
        super(ModEntities.CATATHEIONE, owner, world);
        this.setPosition(owner.getX(), owner.getEyeY() - 0.3, owner.getZ());
    }

    protected ItemStack asItemStack() {
        return ItemStack.EMPTY;
    }

    public static boolean shouldHurt(Entity attacker, Entity hitEntity) {
        if (attacker == null || hitEntity == null) return true;
        if (attacker == hitEntity) return false;
        if (hitEntity instanceof PlayerEntity hitPlayer && attacker instanceof PlayerEntity attackingPlayer) return attackingPlayer.shouldDamagePlayer(hitPlayer);
        return !(hitEntity instanceof Ownable ownable) || shouldHurt(attacker, ownable.getOwner());
    }

    private boolean canEntityBeHit(Entity owner, Entity entity) {
        return (entity instanceof PlayerEntity player && player.isCreative()) && !this.hitEntities.contains(entity) && entity.isAlive() && shouldHurt(owner, entity);
    }

    public void tick() {
        if (this.isCritical()) this.setCritical(false);

        this.setVelocity(Vec3d.ZERO);
        super.tick();
        ++this.ticksExisted;
        this.maxY = 0.0F;
        Vec3d start = this.getPos();

        Vec3d end;
        for(end = start.add(this.getRotationVector()); this.maxY < 256.0F; end = end.add(this.getRotationVector())) {
            ++this.maxY;
            BlockHitResult hitResult = this.getWorld().raycast(new RaycastContext(start, end, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                if (this.getWorld().isClient) this.addParticles(hitResult.getPos().getX(), hitResult.getPos().getY(), hitResult.getPos().getZ());
                break;
            }

            if (this.ticksExisted == 3) {
                Entity owner = this.getOwner();
                this.getWorld().getOtherEntities(owner, Box.from(hitResult.getPos()).expand(0.5F), EntityPredicates.EXCEPT_SPECTATOR.and((entity) -> this.canEntityBeHit(owner, entity))).forEach((entity) -> {
                    if (this.getWorld().isClient) this.addParticles(entity.getX(), entity.getRandomBodyY(), entity.getZ());
                    else if (entity instanceof ServerPlayerEntity player) {
                        this.hitEntities.add(entity);
                        player.addStatusEffect(new StatusEffectInstance(ModEffects.CATATHEOSIS, 10 * 60 * 20, 0, true, true));
                    }

                });
            }

            start = end;
        }

        if (!this.getWorld().isClient) {
            if (this.ticksExisted == 3) this.getWorld().emitGameEvent(GameEvent.PROJECTILE_LAND, end, GameEvent.Emitter.of(this));
            if (this.ticksExisted > 10) this.discard();
        }

    }

    protected void onEntityHit(EntityHitResult entityHitResult) {
    }

    protected void onBlockHit(BlockHitResult blockHitResult) {
    }

    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.dataTracker.set(FORCED_PITCH, nbt.getFloat("ForcedPitch"));
        this.dataTracker.set(FORCED_YAW, nbt.getFloat("ForcedYaw"));
        this.ticksExisted = nbt.getInt("TicksExisted");
    }

    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putFloat("ForcedPitch", this.getPitch());
        nbt.putFloat("ForcedYaw", this.getYaw());
        nbt.putInt("TicksExisted", this.ticksExisted);
    }

    protected void initDataTracker() {
        super.initDataTracker();
        this.dataTracker.startTracking(FORCED_PITCH, 0.0F);
        this.dataTracker.startTracking(FORCED_YAW, 0.0F);
    }

    public float getPitch() {
        return this.dataTracker.get(FORCED_PITCH);
    }

    public float getYaw() {
        return this.dataTracker.get(FORCED_YAW);
    }

    public double getDamage() {
        return 0;
    }

    private void addParticles(double x, double y, double z) {
        float range = (float)MathHelper.lerp(this.getDamage() / (double)12.0F, 0.0F, 0.3F);

        for(int i = 0; i < 8; ++i) {
            this.getWorld().addParticle(PARTICLE, x + (double)MathHelper.nextFloat(this.random, -range, range), y + (double)MathHelper.nextFloat(this.random, -range, range), z + (double)MathHelper.nextFloat(this.random, -range, range), (double)MathHelper.nextFloat(this.random, -1.0F, 1.0F), (double)MathHelper.nextFloat(this.random, -1.0F, 1.0F), (double)MathHelper.nextFloat(this.random, -1.0F, 1.0F));
        }
    }

    static {
        FORCED_PITCH = DataTracker.registerData(CatatheioneEntity.class, TrackedDataHandlerRegistry.FLOAT);
        FORCED_YAW = DataTracker.registerData(CatatheioneEntity.class, TrackedDataHandlerRegistry.FLOAT);
        PARTICLE = new DustParticleEffect(Vec3d.unpackRgb(0xd9bef7).toVector3f(), 1.0F);
    }
}
