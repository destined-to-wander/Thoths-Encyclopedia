package com.destinedtowander.common.effects;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class MultiColorEffect extends StatusEffect {
    private final int alternateColor;
    private boolean altColor = false;

    public MultiColorEffect(StatusEffectCategory category, int mainColor, int alternateColor) {
        super(category, mainColor);
        this.alternateColor = alternateColor;
    }

    public int getAlternateColor() {
        return alternateColor;
    }

    public int getMainColor() {
        return super.getColor();
    }
}
