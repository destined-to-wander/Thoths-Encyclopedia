package com.destinedtowander.common.entities;

import com.destinedtowander.ThothsEncyclopedia;
import com.destinedtowander.common.index.ModEntities;
import com.destinedtowander.common.items.hunter.BolaEffectManager;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BolaEntity extends ProjectileEntity {
    private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(BolaEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
    private static final TrackedData<Boolean> SHOT_FROM_CROSSBOW = DataTracker.registerData(BolaEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    double damage = 1;

    public BolaEntity(EntityType<? extends BolaEntity> entityType, World world) {
        super(entityType, world);
    }

    public BolaEntity(World world, LivingEntity owner, ItemStack stack) {
        this(world, owner.getX(), owner.getEyeY() - (double)0.1f, owner.getZ(), stack);
        this.setOwner(owner);
    }

    public BolaEntity(World world, double x, double y, double z, ItemStack stack) {
        this(ModEntities.BOLA, world);
        this.setPosition(x, y, z);
        if (!stack.isEmpty()) this.dataTracker.set(ITEM, stack.copy());
    }

    public BolaEntity(World world, LivingEntity entity, double x, double y, double z, ItemStack stack) {
        this(world, x, y, z, stack);
        this.setOwner(entity);
    }

    @Override
    protected boolean canHit(Entity entity) {
        return !entity.equals(this.getOwner()) && super.canHit(entity);
    }

    public ItemStack getItem() {
        return this.dataTracker.get(ITEM);
    }

    @Override
    protected void initDataTracker() {
        this.dataTracker.startTracking(ITEM, ItemStack.EMPTY);
    }

    @Nullable
    protected EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) {
        return ProjectileUtil.getEntityCollision(this.getWorld(), this, currentPosition, nextPosition, this.getBoundingBox().stretch(this.getVelocity()).expand(0.5), this::canHit);
    }

    @Override
    public boolean shouldRender(double distance) {
        double d = this.getBoundingBox().getAverageSideLength() * 4.0;
        if (Double.isNaN(d)) d = 4.0;
        return distance < (d *= 64.0) * d;
    }

    @Override
    public void tick() {
        Vec3d vec3d2;
        VoxelShape voxelShape;
        super.tick();
        Entity owner = this.getOwner();
        Vec3d vec3d = this.getVelocity();
        if (this.prevPitch == 0.0f && this.prevYaw == 0.0f) {
            double d = vec3d.horizontalLength();
            this.setYaw((float)(MathHelper.atan2(vec3d.x, vec3d.z) * 57.2957763671875));
            this.setPitch((float)(MathHelper.atan2(vec3d.y, d) * 57.2957763671875));
            this.prevYaw = this.getYaw();
            this.prevPitch = this.getPitch();
        }
        BlockPos blockPos = this.getBlockPos();
        BlockState blockState = this.getWorld().getBlockState(blockPos);
        if (!(blockState.isAir() || (voxelShape = blockState.getCollisionShape(this.getWorld(), blockPos)).isEmpty())) {
            vec3d2 = this.getPos();
            for (Box box : voxelShape.getBoundingBoxes()) {
                if (!box.offset(blockPos).contains(vec3d2)) continue;
                break;
            }
        }
        Vec3d vec3d3 = this.getPos();
        vec3d2 = vec3d3.add(vec3d);
        HitResult hitResult = this.getWorld().raycast(new RaycastContext(vec3d3, vec3d2, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
        if (hitResult.getType() != HitResult.Type.MISS) vec3d2 = hitResult.getPos();

        while (!this.isRemoved()) {
            EntityHitResult entityHitResult = this.getEntityCollision(vec3d3, vec3d2);
            if (entityHitResult != null) hitResult = entityHitResult;

            if (hitResult instanceof EntityHitResult result) {
                Entity hitEntity = result.getEntity();
                if (hitEntity.equals(owner) || hitEntity instanceof PlayerEntity hitPlayer && owner instanceof PlayerEntity player && !player.shouldDamagePlayer(hitPlayer)) {
                    hitResult = null;
                    entityHitResult = null;
                }
            }
            if (hitResult != null && hitResult.getType() != HitResult.Type.MISS) {
                this.onCollision(hitResult);
                this.velocityDirty = true;
            }
            if (entityHitResult == null) break;
            hitResult = null;
        }

        vec3d = this.getVelocity();
        double e = vec3d.x;
        double f = vec3d.y;
        double g = vec3d.z;
        double h = this.getX() + e;
        double j = this.getY() + f;
        double k = this.getZ() + g;
        double l = vec3d.horizontalLength();
        this.setYaw((float)(MathHelper.atan2(e, g) * 57.2957763671875));
        this.setPitch((float)(MathHelper.atan2(f, l) * 57.2957763671875));
        this.setPitch(PersistentProjectileEntity.updateRotation(this.prevPitch, this.getPitch()));
        this.setYaw(PersistentProjectileEntity.updateRotation(this.prevYaw, this.getYaw()));
        float m = 0.99f;
        if (this.isTouchingWater()) {
            for (int o = 0; o < 4; ++o) {
                this.getWorld().addParticle(ParticleTypes.BUBBLE, h - e * 0.25, j - f * 0.25, k - g * 0.25, e, f, g);
            }
            m = 0.8f;
        }
        this.setVelocity(vec3d.multiply(m));
        if (!this.hasNoGravity()) {
            Vec3d vec3d4 = this.getVelocity();
            this.setVelocity(vec3d4.x, vec3d4.y - (double)0.05f, vec3d4.z);
        }
        this.setPosition(h, j, k);
        this.checkBlockCollision();
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        Entity attacker;
        super.onEntityHit(entityHitResult);
        Entity entity = entityHitResult.getEntity();

        if ((attacker = this.getOwner()) != null && attacker instanceof LivingEntity livingEntity) livingEntity.onAttacking(entity);

        boolean bl = entity.getType() == EntityType.ENDERMAN;
        int j = entity.getFireTicks();
        if (this.isOnFire() && !bl) entity.setOnFireFor(5);
        if (entity.damage(this.getDamageSources().thrown(this, this.getOwner()), 0)) {
            if (bl) return;

            if (entity instanceof LivingEntity livingEntity) {
                double d = Math.max(0.0, 1.0 - livingEntity.getAttributeValue(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE));
                Vec3d vec3d = this.getVelocity().multiply(1.0, 0.0, 1.0).normalize().multiply(0.6 * d);
                if (vec3d.lengthSquared() > 0.0) livingEntity.addVelocity(vec3d.x, 0.1, vec3d.z);

                if (!this.getWorld().isClient && attacker instanceof LivingEntity) {
                    EnchantmentHelper.onUserDamaged(livingEntity, attacker);
                    EnchantmentHelper.onTargetDamaged((LivingEntity)attacker, livingEntity);
                }

                this.onHit(livingEntity);

                if (!this.getWorld().isClient &&
                    attacker instanceof ServerPlayerEntity serverPlayerEntity &&
                    !entity.isAlive() &&
                    this.dataTracker.get(SHOT_FROM_CROSSBOW)) {
                    Criteria.KILLED_BY_CROSSBOW.trigger(serverPlayerEntity, List.of(entity));
                }
            }
            // TODO: figure out a hitsound at some point
            // this.playSound(this.sound, 1.0f, 1.2f / (this.random.nextFloat() * 0.2f + 0.9f));
            this.discard();
        } else {
            entity.setFireTicks(j);
            this.setVelocity(this.getVelocity().multiply(-0.1));
            this.setYaw(this.getYaw() + 180.0f);
            this.prevYaw += 180.0f;
            if (!this.getWorld().isClient && this.getVelocity().lengthSquared() < 1.0E-7) {
                this.dropStack(this.dataTracker.get(ITEM), 0.1f);
                this.discard();
            }
        }
    }

    protected void onHit(LivingEntity hitEntity) {
        BolaEffectManager.BolaEffectBuilder.buildFromItem(this.getItem()).apply(hitEntity, this);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient && hitResult.getType() != HitResult.Type.MISS) {
            this.getWorld().sendEntityStatus(this, EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES);
            this.discard();
        }
    }
}
