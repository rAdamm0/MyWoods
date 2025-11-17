package com.mywoods.datagen;

import com.mywoods.Blocks;
import com.mywoods.Items;
import com.mywoods.MyWoods;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.minecraft.client.data.models.blockstates.*;

@EventBusSubscriber(modid = MyWoods.MOD_ID)
public class MyWoodsModelProvider extends ModelProvider {
    public MyWoodsModelProvider(PackOutput output) {
        super(output, MyWoods.MOD_ID);
    }



    @Override
    protected void registerModels(BlockModelGenerators blockModelGenerators, ItemModelGenerators itemModelGenerators) {
        // Model registration logic goes here
        blockModelGenerators.woodProvider(Blocks.POPLAR_LOG.value());
        blockModelGenerators.woodProvider(Blocks.STRIPPED_POPLAR_LOG.value());

        blockModelGenerators.createTrivialCube(Blocks.POPLAR_PLANKS.value());
        blockModelGenerators.createTrivialCube(Blocks.POPLAR_WOOD.value());
        blockModelGenerators.createTrivialCube(Blocks.POPLAR_LEAVES.value());

        TextureMapping textureMappingOff = TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(MyWoods.MOD_ID,"block/toggler_off"));
        ResourceLocation togglerModeOff = ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(MyWoods.MOD_ID, "block/toggler_off"), textureMappingOff, blockModelGenerators.modelOutput);

        TextureMapping textureMappingOn = TextureMapping.cube(ResourceLocation.fromNamespaceAndPath(MyWoods.MOD_ID,"block/toggler_on"));
        ResourceLocation togglerModeOn = ModelTemplates.CUBE_ALL.create(ResourceLocation.fromNamespaceAndPath(MyWoods.MOD_ID, "block/toggler_on"), textureMappingOff, blockModelGenerators.modelOutput);

        // Wrap the model locations into MultiVariant instances.
        // These helpers should exist in 1.21.8 BlockModelGenerators.
        MultiVariant togglerOffMulti = BlockModelGenerators.plainVariant(togglerModeOff);
        MultiVariant togglerOnMulti  = BlockModelGenerators.plainVariant(togglerModeOn);

        // PropertyDispatch<MultiVariant>, NOT VariantMutator
        PropertyDispatch<MultiVariant> LIT_DISPATCH = PropertyDispatch
                .initial(BlockStateProperties.LIT)  // "initial" because the value type is MultiVariant
                .select(true,  togglerOnMulti)
                .select(false, togglerOffMulti);

        blockModelGenerators.blockStateOutput.accept(
                        MultiVariantGenerator
                        .dispatch(Blocks.TOGGLER.value())
                        .with(LIT_DISPATCH));

        ItemModel.Unbaked togglerItemModel = ItemModelUtils.plainModel(togglerModeOff);
        itemModelGenerators.itemModelOutput.accept(Items.TOGGLER.value(), togglerItemModel);

    }

    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event){
        event.createProvider(MyWoodsModelProvider::new);
    }
}
