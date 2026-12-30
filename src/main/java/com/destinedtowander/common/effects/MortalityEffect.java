package com.destinedtowander.common.effects;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.GameMode;

public class MortalityEffect extends IncurableEffect{
    public MortalityEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity instanceof ServerPlayerEntity serverPlayer && serverPlayer.isCreative()) serverPlayer.changeGameMode(GameMode.SURVIVAL);

        super.applyUpdateEffect(entity, amplifier);
    }
}
