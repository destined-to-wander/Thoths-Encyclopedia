package com.destinedtowander.common.items.hunter.effects;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.potion.PotionUtil;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;

public record BolaPotionEffect(List<StatusEffectInstance> instances, boolean extendExisting, boolean amplifyExisting) implements IBolaEffect {
    public BolaPotionEffect(List<StatusEffectInstance> effect) {
        this(effect, true, true);
    }

    @Override
    public String getName() {
        return "Potion";
    }

    @Override
    public NbtCompound writeToNbt() {
        ItemStack temp = new ItemStack(Items.STICK);
        PotionUtil.setCustomPotionEffects(temp, instances);
        return temp.getNbt();
    }

    @Override
    public void apply(@Nullable Entity owner, ProjectileEntity projectile, LivingEntity entity) {
        for (StatusEffectInstance instance: instances) {
            int duration = instance.getDuration();
            int amplifier = instance.getAmplifier();
            StatusEffectInstance existing = entity.getStatusEffect(instance.getEffectType());
            if (existing != null) {
                if (extendExisting) duration += existing.getDuration();
                if (amplifyExisting) amplifier += existing.getAmplifier();
            }

            entity.addStatusEffect(new StatusEffectInstance(instance.getEffectType(), duration, amplifier), owner);
        }
    }
}
