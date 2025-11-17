package com.mywoods;

import net.minecraft.world.level.block.RotatedPillarBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(MyWoods.MOD_ID)
public class MyWoods{
    public static final String MOD_ID = "mywoods";

    public MyWoods(IEventBus eventBus, ModContainer modContainer){
        Blocks.BLOCKS.register(eventBus);
        Items.ITEMS.register(eventBus);
        CreativeTabs.TABS.register(eventBus);
    }
}