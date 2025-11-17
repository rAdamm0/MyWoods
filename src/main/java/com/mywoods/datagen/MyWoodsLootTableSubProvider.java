package com.mywoods.datagen;

import com.mywoods.Blocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.Set;

public class MyWoodsLootTableSubProvider extends BlockLootSubProvider {
    protected MyWoodsLootTableSubProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.DEFAULT_FLAGS, registries);
    }

    @Override
    public Iterable<Block> getKnownBlocks() {
        return List.of(Blocks.POPLAR_LOG.value());
    }

    @Override
    protected void generate() {
        this.dropSelf(Blocks.POPLAR_LOG.value());
    }
}
