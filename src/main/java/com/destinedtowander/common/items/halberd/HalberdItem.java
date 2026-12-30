package com.destinedtowander.common.items.halberd;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.UUID;

public class HalberdItem extends ToolItem implements Vanishable{
    private static final EntityAttributeModifier REACH_MODIFIER = new EntityAttributeModifier(UUID.fromString("911af262-067d-4da2-854c-20f03cc2dd8b"), "Weapon modifier", 1, EntityAttributeModifier.Operation.ADDITION);

    /*
    private final AngularWeapon angularWeapon;
    private final PiercingWeapon piercingWeapon;
    private final AttackRange attackRange;
    private final SwingAnimation swingAnimation;
    private final UseEffects useEffects;*/

    private final Multimap<EntityAttribute, EntityAttributeModifier> attributeModifiers;

    @Override
    public Multimap<EntityAttribute, EntityAttributeModifier> getAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.MAINHAND) {
            ImmutableMultimap.Builder<EntityAttribute, EntityAttributeModifier> builder = ImmutableMultimap.builder();
            builder.putAll(this.attributeModifiers); // attack damage + speed
            builder.put(ReachEntityAttributes.ATTACK_RANGE, REACH_MODIFIER); // reach
            return builder.build();
        }
        return super.getAttributeModifiers(slot);
    }

    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        if (!world.isClient()) {
            //this.angularWeapon.damageEntities(stack, remainingUseTicks, user, user.getActiveHand() == Hand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
        }
    }

    public HalberdItem(ToolMaterial material, float attackDuration, int attackDamage, float attackSpeed, Settings settings) {
        super(material, settings);

        /*
        this.angularWeapon = new KineticWeapon(10, (int)(delay * 20.0F), KineticWeapon.Condition.ofAttackerSpeed((int)(dismountTime * 20.0F), dismountThreshold), KineticWeapon.Condition.ofAttackerSpeed((int)(knockbackTime * 20.0F), knockbackThreshold), KineticWeapon.Condition.ofRelativeSpeed((int)(damageTime * 20.0F), damageThreshold), 0.38F, damageMultiplier, Optional.of(tier == ToolMaterials.WOOD ? ModSoundEvents.SPEAR_WOOD_USE : ModSoundEvents.SPEAR_USE), Optional.of(tier == ToolMaterials.WOOD ? ModSoundEvents.SPEAR_WOOD_HIT : ModSoundEvents.SPEAR_HIT));
        this.piercingWeapon = new PiercingWeapon(true, false, Optional.of(ModSoundEvents.SPEAR_ATTACK), Optional.of(ModSoundEvents.SPEAR_HIT));
        this.attackRange = new AttackRange(2.0F, 4.5F, 2.0F, 6.5F, 0.125F, 0.5F);
        this.swingAnimation = new SwingAnimation(SwingAnimationType.STAB, (int)(attackDuration * 20.0F));
        this.useEffects = new UseEffects(true, false, 1.0F);*/

        float attackDamage1 = (float) attackDamage + material.getAttackDamage();
        ImmutableMultimap.Builder<EntityAttribute, EntityAttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(
            EntityAttributes.GENERIC_ATTACK_DAMAGE,
            new EntityAttributeModifier(ATTACK_DAMAGE_MODIFIER_ID, "Weapon modifier", attackDamage1, EntityAttributeModifier.Operation.ADDITION)
        );
        builder.put(
            EntityAttributes.GENERIC_ATTACK_SPEED,
            new EntityAttributeModifier(ATTACK_SPEED_MODIFIER_ID, "Weapon modifier", attackSpeed, EntityAttributeModifier.Operation.ADDITION)
        );
        this.attributeModifiers = builder.build();
    }

    @Override
    public boolean canMine(BlockState state, World world, BlockPos pos, PlayerEntity miner) {
        return !miner.isCreative();
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.damage(1, attacker, e -> e.sendEquipmentBreakStatus(EquipmentSlot.MAINHAND));
        return true;
    }

}