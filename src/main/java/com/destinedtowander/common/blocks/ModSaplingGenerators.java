package com.destinedtowander.common.blocks;

import com.destinedtowander.common.index.ModFeatures;
import net.minecraft.block.sapling.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import org.jetbrains.annotations.Nullable;

public class ModSaplingGenerators {
    public static SaplingGenerator CinnamonSaplingGenerator = new SaplingGenerator() {
        @Override
        protected @Nullable RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean bees) {
            return ModFeatures.ModConfiguredFeatures.CINNAMON;
        }
    };

    public static SaplingGenerator FrostbarkSaplingGenerator = new SaplingGenerator() {
        @Override
        protected @Nullable RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean bees) {
            return ModFeatures.ModConfiguredFeatures.FROSTBARK;
        }
    };

    public static SaplingGenerator AmethineSaplingGenerator = new SaplingGenerator() {
        @Override
        protected @Nullable RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean bees) {
            return ModFeatures.ModConfiguredFeatures.AMETHINE;
        }
    };

    public static SaplingGenerator LemonSaplingGenerator = new SaplingGenerator() {
        @Override
        protected @Nullable RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean bees) {
            return ModFeatures.ModConfiguredFeatures.LEMON;
        }
    };
}
