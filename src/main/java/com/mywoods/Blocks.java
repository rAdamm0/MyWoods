package com.mywoods;

import com.fasterxml.jackson.databind.annotation.JsonAppend;
import com.mywoods.block.TogglerBlock;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.ReloadableServerRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Blocks {

    private static final float BREAK_TIME = 1f;
    private static final BlockBehaviour.Properties WOOD_PROPERTIES = BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_LOG)
            .requiresCorrectToolForDrops();

    private static final BlockBehaviour.Properties LEAVES_PROPERTIES = BlockBehaviour.Properties.of()
            .ignitedByLava()
            .mapColor(net.minecraft.world.level.block.Blocks.OAK_LEAVES.defaultMapColor())
            .sound(SoundType.GRASS)
            .destroyTime(0.2f)
            .noOcclusion()
            .isViewBlocking((state, reader, pos) -> false)
            .isRedstoneConductor((state, reader, pos) -> false);

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.createBlocks(MyWoods.MOD_ID);

    public static final Holder<Block> POPLAR_LOG = createPillar("poplar_log", WOOD_PROPERTIES);
    public static final Holder<Block> POPLAR_PLANKS = createBlock("poplar_planks", WOOD_PROPERTIES);
    public static final Holder<Block> POPLAR_WOOD = createBlock("poplar_wood", WOOD_PROPERTIES);
    public static final Holder<Block> STRIPPED_POPLAR_LOG = createPillar("stripped_poplar_log", WOOD_PROPERTIES);
    public static final Holder<Block> POPLAR_LEAVES = createBlock("poplar_leaves",LEAVES_PROPERTIES);


    public static final Holder<Block> TOGGLER = BLOCKS.register("toggler",(rl)->new TogglerBlock(WOOD_PROPERTIES.setId(ResourceKey.create(Registries.BLOCK,rl))));

    private static Holder<Block> createBlock(String name, BlockBehaviour.Properties properties) {
        return BLOCKS.register(name, (resourceLocation) -> new Block(properties
                .setId(ResourceKey.create(Registries.BLOCK, resourceLocation))));
    }

    private static Holder<Block> createPillar(String name, BlockBehaviour.Properties properties) {
        return BLOCKS.register(name, (resourceLocation) -> new RotatedPillarBlock(properties.
                setId(ResourceKey.create(Registries.BLOCK, resourceLocation))));

    }


}
