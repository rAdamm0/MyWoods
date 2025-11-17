package com.mywoods;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Items {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(MyWoods.MOD_ID);

    public static final Holder<Item> POPLAR_LOG = createBlockItem("poplar_log", Blocks.POPLAR_LOG);
    public static final Holder<Item> POPLAR_PLANK = createBlockItem("poplar_planks", Blocks.POPLAR_PLANKS);
    public static final Holder<Item> POPLAR_WOOD = createBlockItem("poplar_wood", Blocks.POPLAR_WOOD);
    public static final Holder<Item> STRIPPED_POPLAR_LOG = createBlockItem("stripped_poplar_log", Blocks.STRIPPED_POPLAR_LOG);
    public static final Holder<Item> POPLAR_LEAVES = createBlockItem("poplar_leaves", Blocks.POPLAR_LEAVES);

    //TOGGLER ITEM
    public static final Holder<Item> TOGGLER = createBlockItem("toggler", Blocks.TOGGLER);

    private static Holder<Item> createBlockItem(String name, Holder<? extends net.minecraft.world.level.block.Block> blockHolder) {
        return ITEMS.register(name, (resourceLocation) -> new BlockItem(blockHolder.value(), new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, resourceLocation))));
    }
}
