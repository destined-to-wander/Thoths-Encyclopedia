package com.destinedtowander.common.index;

import com.destinedtowander.common.effects.IncurableEffect;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class ModEffects {
    public static final StatusEffect REND = Registry.register(Registries.STATUS_EFFECT, id("rend"),
        new IncurableEffect(StatusEffectCategory.HARMFUL, 0xe61c1c)
    );

    public static void register() {}
}
