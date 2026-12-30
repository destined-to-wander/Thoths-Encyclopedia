package com.destinedtowander.common.items;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.BiFunction;

public class AlternateBlockItem extends BlockItem {
    protected final BiFunction<BlockState, ItemPlacementContext, BlockState> altBlockState;
    public AlternateBlockItem(Block block, BiFunction<BlockState, ItemPlacementContext, BlockState> altState, Settings settings) {
        super(block, settings);
        altBlockState = altState;
    }

    @Override
    public void appendBlocks(Map<Block, Item> map, Item item) {
        super.appendBlocks(map, getBlock().asItem());
    }

    @Override
    protected @Nullable BlockState getPlacementState(ItemPlacementContext context) {
        BlockState original = super.getPlacementState(context);
        return altBlockState.apply(original, context);
    }
}
