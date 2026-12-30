package com.destinedtowander.common.index;

import net.minecraft.entity.damage.DamageEffects;
import net.minecraft.entity.damage.DamageScaling;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.damage.DeathMessageType;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class ModDamageTypes {
    public static RegistryKey<DamageType> FEEDBACK = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, id("feedback"));
    public static RegistryKey<DamageType> REND = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, id("rend"));

    public static void bootstrap(Registerable<DamageType> context) {
        context.register(FEEDBACK, new DamageType(
            "feedback", // message_id -> death.attack.custom_damage
            DamageScaling.NEVER,
            0.1f,
            DamageEffects.HURT,
            DeathMessageType.DEFAULT
        ));
        context.register(REND, new DamageType(
            "rend", // message_id -> death.attack.custom_damage
            DamageScaling.NEVER,
            0.1f,
            DamageEffects.HURT,
            DeathMessageType.DEFAULT
        ));
    }
}
