package com.destinedtowander;

import com.destinedtowander.client.particle.ModParticles;
import com.destinedtowander.common.index.ModScreenHandlers;
import com.destinedtowander.common.index.*;
import com.destinedtowander.common.items.hunter.BolaEffectManager;
import net.fabricmc.api.ModInitializer;

import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ThothsEncyclopedia implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("Thothpedia");
	public static final String MOD_ID = "thothpedia";

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}

	public static final RecipeBookCategory RECIPE_TYPE_FIRING = RecipeBookCategory.valueOf("THOTHPEDIA_FIRING");

	@Override
	public void onInitialize() {
		ModBlockSetTypes.register();
		ModWoodTypes.register();
		ModSoundEvents.register();
		ModRecipeTypes.register();
		ModRecipeSerializers.register();
		ModScreenHandlers.register();
		ModEffects.register();
		ModEnchantments.register();
		ModBlocks.register();

		ModBlocks.logBlockStates(ModBlocks.LEMON_SAPLING, "Lemon Sapling");
		ModBlocks.logBlockStates(ModBlocks.FROSTBARK_SAPLING, "Frostbark Sapling");
		ModBlocks.logBlockStates(ModBlocks.CINNAMON_SAPLING, "Cinnamon Sapling");
		ModBlocks.logBlockStates(ModBlocks.AMETHINE_SAPLING, "Amethine Sapling");

		ModBlockEntities.register();
		ModItems.register();
		ModItemGroup.register();
		ModTrades.register();
		ModParticles.register();

		BolaEffectManager.register();
		BolaEffectManager.registerWeights();
	}
}