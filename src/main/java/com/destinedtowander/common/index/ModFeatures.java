package com.destinedtowander.common.index;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.*;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.OptionalInt;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class ModFeatures {
    public static class ModPlacedFeatures {
        public static final RegistryKey<PlacedFeature> CINNAMON = PlacedFeatures.of("cinnamon");
        public static final RegistryKey<PlacedFeature> FROSTBARK = PlacedFeatures.of("frostbark");
        public static final RegistryKey<PlacedFeature> LEMON = PlacedFeatures.of("lemon");
        public static final RegistryKey<PlacedFeature> AMETHINE = PlacedFeatures.of("amethine");

        public static void bootstrap(Registerable<PlacedFeature> context) {
            RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
            PlacedFeatures.register(context, CINNAMON, registryEntryLookup.getOrThrow(ModConfiguredFeatures.CINNAMON), PlacedFeatures.wouldSurvive(ModBlocks.CINNAMON_SAPLING));
            PlacedFeatures.register(context, FROSTBARK, registryEntryLookup.getOrThrow(ModConfiguredFeatures.FROSTBARK), PlacedFeatures.wouldSurvive(ModBlocks.FROSTBARK_SAPLING));
            PlacedFeatures.register(context, LEMON, registryEntryLookup.getOrThrow(ModConfiguredFeatures.LEMON), PlacedFeatures.wouldSurvive(ModBlocks.LEMON_SAPLING));
            PlacedFeatures.register(context, AMETHINE, registryEntryLookup.getOrThrow(ModConfiguredFeatures.AMETHINE), PlacedFeatures.wouldSurvive(ModBlocks.AMETHINE_SAPLING));
        }
    }

    public static class ModConfiguredFeatures {
        public static final RegistryKey<ConfiguredFeature<?, ?>> CINNAMON = registerKey("cinnamon");
        public static final RegistryKey<ConfiguredFeature<?, ?>> FROSTBARK = registerKey("frostbark");
        public static final RegistryKey<ConfiguredFeature<?, ?>> LEMON = registerKey("lemon");
        public static final RegistryKey<ConfiguredFeature<?, ?>> AMETHINE = registerKey("amethine");

        private static TreeFeatureConfig.Builder builder(Block log, Block leaves, int baseHeight, int firstRandomHeight, int secondRandomHeight, int radius) {
            return new TreeFeatureConfig.Builder(
                BlockStateProvider.of(log),
                new StraightTrunkPlacer(baseHeight, firstRandomHeight, secondRandomHeight),
                BlockStateProvider.of(leaves),
                new BlobFoliagePlacer(ConstantIntProvider.create(radius), ConstantIntProvider.create(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)
            );
        }

        private static TreeFeatureConfig.Builder cinnamon() {
            return new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.CINNAMON_LOG),
                new StraightTrunkPlacer(3, 11, 0),
                BlockStateProvider.of(ModBlocks.CINNAMON_LEAVES),
                new BlobFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(4), 4),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
            ).ignoreVines();
        }

        private static TreeFeatureConfig.Builder frostbark() {
            return new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.FROSTBARK_LOG),
                new StraightTrunkPlacer(3, 11, 0),
                BlockStateProvider.of(ModBlocks.FROSTBARK_LEAVES),
                new BlobFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(4), 4),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
            ).ignoreVines();
        }

        private static TreeFeatureConfig.Builder lemon() {
            return new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.LEMON_LOG),
                new StraightTrunkPlacer(3, 11, 0),
                BlockStateProvider.of(ModBlocks.LEMON_LEAVES),
                new BlobFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(4), 4),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
            ).ignoreVines();
        }

        private static TreeFeatureConfig.Builder amethine() {
            return new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.AMETHINE_DENDRITE),
                new StraightTrunkPlacer(3, 11, 0),
                BlockStateProvider.of(ModBlocks.AMETHINE_LEAVES),
                new BlobFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(4), 4),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
            ).ignoreVines();
        }

        public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name){
            return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, id(name));
        }

        private static <FC extends FeatureConfig, F extends Feature<FC>> void registerConfiguredFeature(Registerable<ConfiguredFeature<?, ?>> context, RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration){
            context.register(key, new ConfiguredFeature<>(feature, configuration));
        }

        public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
            registerConfiguredFeature(context, ModConfiguredFeatures.CINNAMON, Feature.TREE, ModConfiguredFeatures.cinnamon().build());
            registerConfiguredFeature(context, ModConfiguredFeatures.FROSTBARK, Feature.TREE, ModConfiguredFeatures.frostbark().build());
            registerConfiguredFeature(context, ModConfiguredFeatures.LEMON, Feature.TREE, ModConfiguredFeatures.lemon().build());
            registerConfiguredFeature(context, ModConfiguredFeatures.AMETHINE, Feature.TREE, ModConfiguredFeatures.amethine().build());
        }
    }
}
