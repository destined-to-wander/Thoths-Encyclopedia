package com.destinedtowander.common.items;

import com.destinedtowander.common.Infrastructure.IAberratedSculkShrieker;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class AlternateBlockItem extends BlockItem {
    public AlternateBlockItem(Block block, Settings settings) {
        super(block, settings);
    }

    @Override
    public void appendBlocks(Map<Block, Item> map, Item item) {
        super.appendBlocks(map, getBlock().asItem());
    }

    @Override
    protected @Nullable BlockState getPlacementState(ItemPlacementContext context) {
        BlockState state = super.getPlacementState(context);
        if (state != null) return state.with(IAberratedSculkShrieker.ABERRATED, true);
        return null;
    }
}
