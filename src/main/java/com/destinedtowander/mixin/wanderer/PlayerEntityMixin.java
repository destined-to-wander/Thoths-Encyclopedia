package com.destinedtowander.mixin.wanderer;

import com.destinedtowander.common.cca.WanderersComponent;
import com.destinedtowander.common.index.*;
import com.destinedtowander.common.items.wanderers.WanderersSwordItem;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin extends LivingEntity {

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @ModifyReturnValue(method = "getOffGroundSpeed", at = @At("RETURN"))
    public float airSpeed(float original) {
        if (((PlayerEntity)(Object)this).getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.WANDERERS_CHESTPLATE)) return original * 1.6F;
        return original;
    }

    @WrapMethod(method = "handleFallDamage")
    private boolean increaseSafeFallDistance(float fallDistance, float damageMultiplier, DamageSource damageSource, Operation<Boolean> original) {
        float fallDistWBoots = fallDistance;
        if (((PlayerEntity)(Object)this).getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.WANDERERS_BOOTS)) fallDistWBoots -= 5;
        return original.call(fallDistWBoots, damageMultiplier, damageSource);
    }

    @WrapOperation(
        method = {"applyDamage"},
        at = {@At(
            value = "INVOKE",
            target = "Lnet/minecraft/entity/player/PlayerEntity;modifyAppliedDamage(Lnet/minecraft/entity/damage/DamageSource;F)F"
        )}
    )
    private float swordBlock(PlayerEntity entity, DamageSource source, float amount, Operation<Float> original) {
        float base = original.call(entity, source, amount);
        WanderersComponent wanderersComponent = WanderersComponent.get(entity);
        // parrying
        if (wanderersComponent.isParrying()) {
            Vec3d damagePos = source.getPosition();
            if (damagePos != null) {
                Vec3d rotVec = this.getRotationVec(1.0F);
                Vec3d difference = damagePos.relativize(this.getEyePos()).normalize();
                double angle = difference.dotProduct(rotVec);
                if (angle < -1.0 || angle > 1.0) return base;

                if (angle < -0.35) {
                    World world = this.getWorld();
                    if (world instanceof ServerWorld serverWorld) serverWorld.playSoundFromEntity(null, this,
                        ModSoundEvents.SWORD_PARRY, SoundCategory.HOSTILE, 1.5F, 1.0F + this.getWorld().random.nextFloat() * 0.4F);

                    if (source.getAttacker() instanceof LivingEntity attacker){
                        if (EnchantmentHelper.getLevel(ModEnchantments.FEEDBACK, this.getActiveItem()) > 0) {
                            if (source.getSource() != attacker) {
                                if (source.getSource() instanceof PersistentProjectileEntity projectile) {
                                    projectile.setOwner(this);
                                    projectile.setVelocity(projectile.getVelocity().multiply(-1));
                                }
                            } else {
                                DamageSource feedback = this.getDamageSources().create(ModDamageTypes.FEEDBACK, this);
                                attacker.damage(feedback, base);
                            }
                        }

                        if (EnchantmentHelper.getLevel(ModEnchantments.REND, this.getActiveItem()) > 0) {
                            if (source.getSource() == attacker) {
                                StatusEffectInstance rendInstance = attacker.getStatusEffect(ModEffects.REND);
                                DamageSource rend = this.getDamageSources().create(ModDamageTypes.REND, this);
                                if (rendInstance != null) attacker.damage(rend, (rendInstance.getAmplifier() + 1) * 4);
                                attacker.removeStatusEffect(ModEffects.REND);
                            }
                        }
                    }

                    wanderersComponent.absorbDamage(base);
                    return 0;
                }
            }
        }
        // blocking
        if (wanderersComponent.isBlocking()) {
            Vec3d damagePos = source.getPosition();
            if (damagePos != null) {
                Vec3d rotVec = this.getRotationVec(1.0F);
                Vec3d difference = damagePos.relativize(this.getEyePos()).normalize();
                double angle = difference.dotProduct(rotVec);
                if (angle < (double)-1.0F || angle > (double)1.0F) {
                    return base;
                }

                if (angle < -0.35) {
                    World world = this.getWorld();
                    if (world instanceof ServerWorld serverWorld) serverWorld.playSoundFromEntity(null, this,
                        ModSoundEvents.SWORD_BLOCK, SoundCategory.HOSTILE, 2.0F, 2.0F + this.getWorld().random.nextFloat() * 0.2F);

                    return base / 2.0F;
                }
            } else if (source == this.getWorld().getDamageSources().fall()) {
                Vec3d rotVec = this.getRotationVec(1.0F);
                Vec3d difference = new Vec3d(0.0F, 1.0F, 0.0F);
                double angle = difference.dotProduct(rotVec);
                if (angle < -0.35) {
                    World world = this.getWorld();
                    if (world instanceof ServerWorld serverWorld) serverWorld.playSoundFromEntity(null, this,
                        ModSoundEvents.SWORD_BLOCK, SoundCategory.HOSTILE, 2.0F, 2.0F + this.getWorld().random.nextFloat() * 0.2F);

                    return base / 6.0F;
                }
            }
        }

        return base;
    }

    @WrapOperation(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;damage(Lnet/minecraft/entity/damage/DamageSource;F)Z"))
    private boolean thothpedia$inflictRend(Entity target, DamageSource source, float amount, Operation<Boolean> original, @Local(ordinal = 0) boolean bl) {
        PlayerEntity player = ((PlayerEntity)(Object)this);
        ItemStack itemStack = player.getStackInHand(Hand.MAIN_HAND);

        boolean bl6 = original.call(target, source, amount);
        if (!player.getWorld().isClient && bl6 && bl && target instanceof LivingEntity entity && itemStack.getItem() instanceof WanderersSwordItem && EnchantmentHelper.getLevel(ModEnchantments.REND, itemStack) > 0) {
            StatusEffectInstance rendInstance = entity.getStatusEffect(ModEffects.REND);
            int rendLevel = rendInstance == null ? 0 : (rendInstance.getAmplifier() + 1);
            entity.addStatusEffect(new StatusEffectInstance(ModEffects.REND, 600, rendLevel, false, false, true));
        }

        return bl6;
    }
}
