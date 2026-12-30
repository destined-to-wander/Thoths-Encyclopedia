package com.destinedtowander.common.items.halberd;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import java.util.Optional;


public record AngularWeapon(int contactCooldownTicks, int delayTicks, Optional<AngularWeapon.Condition> dismountConditions, Optional<AngularWeapon.Condition> knockbackConditions, Optional<AngularWeapon.Condition> damageConditions, float forwardMovement, float damageMultiplier, Optional<RegistryEntry<SoundEvent>> sound, Optional<RegistryEntry<SoundEvent>> hitSound) {
    /*
    public static Vec3d getMotion(Entity entity) {
        if (!(entity instanceof PlayerEntity) && entity.hasVehicle()) {
            entity = entity.getRootVehicle();
        }

        return ((MotionAwareEntity)entity).getKnownSpeed().multiply((double)20.0F);
    }

    public void makeSound(Entity causer) {
        this.sound.ifPresent((sound) -> ((SoundExtension)causer.getWorld()).playSound(causer, causer.getX(), causer.getY(), causer.getZ(), sound, causer.getSoundCategory(), 1.0F, 1.0F));
    }

    public void makeLocalHitSound(Entity causer) {
        this.hitSound.ifPresent((sound) -> ((SoundExtension)causer.getWorld()).playLocalSound(causer, (SoundEvent)sound.value(), causer.getSoundCategory(), 1.0F, 1.0F));
    }

    public int computeDamageUseDuration() {
        return this.delayTicks + (Integer)this.damageConditions.map(AngularWeapon.Condition::maxDurationTicks).orElse(0);
    }

    public void damageEntities(ItemStack stack, int ticksRemaining, LivingEntity attacker, EquipmentSlot equipmentSlot) {
        MobSpearHandler handler = (MobSpearHandler)attacker;
        int ticksUsed = stack.getMaxUseTime() - ticksRemaining;
        if (ticksUsed >= this.delayTicks) {
            ticksUsed -= this.delayTicks;
            Vec3d attackerLookVector = attacker.getRotationVector();
            double attackerSpeedProjection = attackerLookVector.dotProduct(getMotion(attacker));
            float actionFactor = attacker instanceof PlayerEntity ? 1.0F : 0.2F;
            AttackRange attackRange = handler.vb$getAttackRangeWith(stack);
            double baseMobDamage = attacker.getAttributeBaseValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
            boolean affected = false;

            for(EntityHitResult hitResult : (Collection) ProjectileUtils.getHitEntitiesAlong(attacker, attackRange, (e) -> PiercingWeapon.canHitEntity(attacker, e), RaycastContext.ShapeType.COLLIDER).map((a) -> List.of(), (e) -> e)) {
                Entity otherEntity = hitResult.getEntity();
                if (otherEntity instanceof EnderDragonPart) {
                    EnderDragonPart part = (EnderDragonPart)otherEntity;
                    otherEntity = part.owner;
                }

                boolean wasStabbed = handler.vb$wasRecentlyStabbed(otherEntity, this.contactCooldownTicks);
                if (!wasStabbed) {
                    handler.vb$rememberStabbedEntity(otherEntity);
                    double targetSpeedProjection = attackerLookVector.dotProduct(getMotion(otherEntity));
                    double relativeSpeed = Math.max((double)0.0F, attackerSpeedProjection - targetSpeedProjection);
                    boolean dealsDismount = this.dismountConditions.isPresent() && ((AngularWeapon.Condition)this.dismountConditions.get()).test(ticksUsed, attackerSpeedProjection, relativeSpeed, (double)actionFactor);
                    boolean dealsKnockback = this.knockbackConditions.isPresent() && ((AngularWeapon.Condition)this.knockbackConditions.get()).test(ticksUsed, attackerSpeedProjection, relativeSpeed, (double)actionFactor);
                    boolean dealsDamage = this.damageConditions.isPresent() && ((AngularWeapon.Condition)this.damageConditions.get()).test(ticksUsed, attackerSpeedProjection, relativeSpeed, (double)actionFactor);
                    if (dealsDismount || dealsKnockback || dealsDamage) {
                        float damageDealt = (float)baseMobDamage + (float) MathHelper.floor(relativeSpeed * (double)this.damageMultiplier);
                        affected |= handler.vb$stabAttack(equipmentSlot, otherEntity, damageDealt, dealsDamage, dealsKnockback, dealsDismount);
                    }
                }
            }

            if (affected) {
                attacker.getWorld().sendEntityStatus(attacker, (byte)2);
                if (attacker instanceof ServerPlayerEntity) {
                    ServerPlayerEntity player = (ServerPlayerEntity)attacker;
                    ModCriteriaTriggers.SPEAR_MOBS_TRIGGER.trigger(player, handler.vb$stabbedEntities((entity) -> entity instanceof LivingEntity));
                }
            }
        }

    }

    public static boolean hasAngularWeapon(ItemStack stack) {
        return get(stack) != null;
    }

    public static @Nullable AngularWeapon get(ItemStack stack) {
        Item var2 = stack.getItem();
        AngularWeapon var10000;
        if (var2 instanceof SpearItem spear) {
            var10000 = spear.getAngularWeapon();
        } else {
            var10000 = null;
        }

        return var10000;
    }*/

    public static record Condition(int maxDurationTicks, float minSpeed, float minRelativeSpeed) {
        public boolean test(int ticksUsed, double attackerSpeed, double relativeSpeed, double entityFactor) {
            return ticksUsed <= this.maxDurationTicks && attackerSpeed >= (double)this.minSpeed * entityFactor && relativeSpeed >= (double)this.minRelativeSpeed * entityFactor;
        }

        public static Optional<AngularWeapon.Condition> ofAttackerRotation(int untilTicks, float minAttackerSpeed) {
            return Optional.of(new AngularWeapon.Condition(untilTicks, minAttackerSpeed, 0.0F));
        }

        public static Optional<AngularWeapon.Condition> ofRelativeSpeed(int untilTicks, float minRelativeSpeed) {
            return Optional.of(new AngularWeapon.Condition(untilTicks, 0.0F, minRelativeSpeed));
        }
    }
}
