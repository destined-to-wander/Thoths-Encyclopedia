package com.destinedtowander.compat.astronomical;

import doctor4t.astronomical.common.init.ModItems;
import net.minecraft.item.Items;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.Ingredient;

public class AstronomicalCompat {
    public static void registerAstralEssenceRecipe() {
        BrewingRecipeRegistry.ITEM_RECIPES.add(new BrewingRecipeRegistry.Recipe<>(Items.GLOWSTONE_DUST, Ingredient.ofItems(ModItems.ASTRAL_FRAGMENT), com.destinedtowander.common.index.ModItems.ASTRAL_ESSENCE));
    }
}
