package com.mywoods.datagen;

import com.mywoods.Blocks;
import com.mywoods.MyWoods;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = MyWoods.MOD_ID)
public class MyWoodsBlockTagsProvider extends BlockTagsProvider {
    public MyWoodsBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MyWoods.MOD_ID);
    }

    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event) {
      event.createProvider(MyWoodsBlockTagsProvider::new);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(Blocks.POPLAR_LOG.value());
    }
}
