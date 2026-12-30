package com.destinedtowander.common.items.wanderers;

import com.destinedtowander.client.ClientUtil;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class WanderersArmorItem extends ArmorItem {

    public WanderersArmorItem(ArmorMaterial material, Type type, Settings settings) {
        super(material, type, settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        if (this.type == Type.CHESTPLATE) tooltip.add(Text.translatable("item.thothpedia.wanderer_chestplate_desc").formatted(Formatting.GOLD));
        else if (this.type == Type.BOOTS) tooltip.add(Text.translatable("item.thothpedia.wanderer_boots_desc").formatted(Formatting.GOLD));
        ClientUtil.addSetBonus(tooltip);
        super.appendTooltip(stack, world, tooltip, context);
    }
}
