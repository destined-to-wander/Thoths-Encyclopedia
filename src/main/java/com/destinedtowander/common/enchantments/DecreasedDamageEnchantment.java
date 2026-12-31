package com.destinedtowander.common.enchantments;

import net.minecraft.entity.EntityGroup;

public class DecreasedDamageEnchantment extends WanderersEnchantment {
    @Override
    public float getAttackDamage(int level, EntityGroup group) {
        return level * -4F;
    }
}
