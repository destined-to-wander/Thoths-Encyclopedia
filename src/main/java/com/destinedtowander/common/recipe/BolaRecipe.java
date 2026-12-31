package com.destinedtowander.common.recipe;

import com.destinedtowander.common.index.ModItems;
import com.destinedtowander.common.index.ModRecipeSerializers;
import com.destinedtowander.common.items.hunter.BolaEffectManager;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class BolaRecipe extends SpecialCraftingRecipe {
    private static final Ingredient STRING = Ingredient.ofItems(Items.STRING);

    public BolaRecipe(Identifier id, CraftingRecipeCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(RecipeInputInventory inventory, World world) {
        boolean haveString = false;
        int weightNum = 0;
        for (int i = 0; i < inventory.size(); ++i) {
            ItemStack itemStack = inventory.getStack(i);
            if (itemStack.isEmpty()) continue;
            if (STRING.test(itemStack)) {
                if (haveString) return false;
                haveString = true;
                continue;
            }
            if (BolaEffectManager.BolaWeightEffects.generateNbtForWeight(itemStack) != null) {
                weightNum++;
                continue;
            }
            return false;
        }
        return haveString && weightNum == 3;
    }

    @Override
    public ItemStack craft(RecipeInputInventory inventory, DynamicRegistryManager registryManager) {
        ItemStack itemStack = new ItemStack(ModItems.BOLA);
        NbtCompound nbtCompound = itemStack.getOrCreateSubNbt(BolaEffectManager.BOLA_KEY);

        NbtList weights = new NbtList();

        for (int i = 0; i < inventory.size(); ++i) {
            ItemStack itemStack2 = inventory.getStack(i);
            if (itemStack2.isEmpty()) continue;
            NbtCompound compound = BolaEffectManager.BolaWeightEffects.generateNbtForWeight(itemStack2);
            if (compound != null) weights.add(compound);
        }

        nbtCompound.put(BolaEffectManager.WEIGHTS_KEY, weights);
        return itemStack;
    }

    @Override
    public boolean fits(int width, int height) {
        return width * height >= 4;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.BOLA;
    }
}
