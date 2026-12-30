package com.destinedtowander.common.enchantments;

import net.minecraft.entity.EntityGroup;

public class RendEnchantment extends WanderersEnchantment {
    @Override
    public float getAttackDamage(int level, EntityGroup group) {
        return level * -4F;
    }
}
