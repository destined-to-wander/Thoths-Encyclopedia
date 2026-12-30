package com.destinedtowander.common.index;

import com.destinedtowander.common.effects.IncurableEffect;
import com.destinedtowander.common.effects.MortalityEffect;
import com.destinedtowander.common.effects.MultiColorEffect;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class ModEffects {
    public static final StatusEffect REND = Registry.register(Registries.STATUS_EFFECT, id("rend"),
        new IncurableEffect(StatusEffectCategory.HARMFUL, 0xe61c1c)
    );

    public static final StatusEffect ABERRATION = Registry.register(Registries.STATUS_EFFECT, id("aberration"),
        new MultiColorEffect(StatusEffectCategory.NEUTRAL, 0xff0000, 0x0000ff)
    );

    public static final StatusEffect CATATHEOSIS = Registry.register(Registries.STATUS_EFFECT, id("catatheosis"),
        new MortalityEffect(StatusEffectCategory.NEUTRAL, 0x735f2c)
    );

    public static void register() {}
}
