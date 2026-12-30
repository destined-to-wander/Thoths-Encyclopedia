package com.destinedtowander.common.items.halberd;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.InteractionEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public record PiercingWeapon(boolean dealsKnockback, boolean dismounts, Optional<RegistryEntry<SoundEvent>> sound, Optional<RegistryEntry<SoundEvent>> hitSound) {
    /*
    public void makeSound(Entity causer) {
        this.sound.ifPresent((sound) -> ((SoundExtension)causer.getWorld()).playSound(causer, causer.getX(), causer.getY(), causer.getZ(), sound, causer.getSoundCategory(), 1.0F, 1.0F));
    }

    public void makeHitSound(Entity causer) {
        this.hitSound.ifPresent((sound) -> causer.getWorld().playSound((PlayerEntity)null, causer.getX(), causer.getY(), causer.getZ(), (SoundEvent)sound.value(), causer.getSoundCategory(), 1.0F, 1.0F));
    }

    public static boolean canHitEntity(Entity jabber, Entity target) {
        if (!target.isInvulnerable() && target.isAlive()) {
            if (target instanceof InteractionEntity) {
                return true;
            } else if (!target.canBeHitByProjectile()) {
                return false;
            } else {
                boolean var10000;
                label25: {
                    if (target instanceof PlayerEntity) {
                        PlayerEntity targetPlayer = (PlayerEntity)target;
                        if (jabber instanceof PlayerEntity) {
                            PlayerEntity jabbingPlayer = (PlayerEntity)jabber;
                            if (!jabbingPlayer.shouldDamagePlayer(targetPlayer)) {
                                break label25;
                            }
                        }
                    }

                    if (!jabber.isConnectedThroughVehicle(target)) {
                        var10000 = true;
                        return var10000;
                    }
                }

                var10000 = false;
                return var10000;
            }
        } else {
            return false;
        }
    }

    public void attack(LivingEntity attacker, EquipmentSlot hand) {
        MobSpearHandler spearHandler = (MobSpearHandler)attacker;
        float damage = (float)attacker.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        ItemStack weapon = attacker.getEquippedStack(hand);
        AttackRange attackRange = spearHandler.vb$getAttackRangeWith(weapon);
        boolean hitSomething = false;

        for(EntityHitResult hitResult : (Collection) ProjectileUtils.getHitEntitiesAlong(attacker, attackRange, (target) -> canHitEntity(attacker, target), RaycastContext.ShapeType.COLLIDER).map((a) -> List.of(), (e) -> e)) {
            hitSomething |= spearHandler.vb$stabAttack(hand, hitResult.getEntity(), damage, true, this.dealsKnockback, this.dismounts);
        }

        spearHandler.vb$onAttack();
        spearHandler.vb$postPiercingAttack();
        if (hitSomething) {
            this.makeHitSound(attacker);
        }

        this.makeSound(attacker);
        attacker.swingHand(Hand.MAIN_HAND, false);
    }

    public static boolean hasPiercingWeapon(ItemStack stack) {
        return get(stack) != null;
    }

    public static @Nullable com.blackgear.vanillabackport.common.level.items.spear.PiercingWeapon get(ItemStack stack) {
        Item var2 = stack.getItem();
        com.blackgear.vanillabackport.common.level.items.spear.PiercingWeapon var10000;
        if (var2 instanceof HalberdItem halberd) {
            var10000 = halberd.getPiercingWeapon();
        } else {
            var10000 = null;
        }

        return var10000;
    }
    */
}
