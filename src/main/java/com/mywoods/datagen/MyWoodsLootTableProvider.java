package com.mywoods.datagen;

import com.mywoods.MyWoods;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = MyWoods.MOD_ID)
public class MyWoodsLootTableProvider {

    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event) {
        event.createProvider((packOutput, lookupProvider)->new LootTableProvider(
                packOutput,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(MyWoodsLootTableSubProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider
        ));
    }
}
