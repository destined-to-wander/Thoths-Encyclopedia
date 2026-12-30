package com.destinedtowander.common.datagen;

import com.destinedtowander.common.index.ModDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class ThothsEncyclopediaDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(ModLootTableGen::new);
        pack.addProvider(ModTagGen.ModBlockTagGen::new);
        pack.addProvider(ModTagGen.ModItemTagGen::new);
        pack.addProvider(ModModelGen::new);
        pack.addProvider(ModRecipeGen::new);
        pack.addProvider(ModRegistryDataGen::new);
        pack.addProvider(ModDamageTypeTagGen::new);
    }

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder) {
        registryBuilder.addRegistry(RegistryKeys.DAMAGE_TYPE, ModDamageTypes::bootstrap);
        DataGeneratorEntrypoint.super.buildRegistry(registryBuilder);
    }
}