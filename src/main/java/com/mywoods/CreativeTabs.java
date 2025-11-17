package com.mywoods;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.BusBuilder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = MyWoods.MOD_ID)
public class CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,MyWoods.MOD_ID);

    public static final Holder<CreativeModeTab> LTR_TAB = TABS.register("ltr", ()->{
        return CreativeModeTab.builder()
                .title(Component.translatable("tab.mywoods.title"))
                .icon(()-> new ItemStack((Blocks.POPLAR_LOG.value())))
                .displayItems((params, output)->{
                    output.accept(Blocks.POPLAR_LOG.value());
                    output.accept(Blocks.POPLAR_PLANKS.value());
                    output.accept(Blocks.POPLAR_WOOD.value());
                    output.accept(Blocks.STRIPPED_POPLAR_LOG.value());
                    output.accept(Blocks.POPLAR_LEAVES.value());
                    output.accept(Blocks.TOGGLER.value());
                })
                .build();
    });

    @SubscribeEvent
    public static void onCreativeModeTabs(final BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS){
            event.accept(new ItemStack(Blocks.POPLAR_LOG.value()));
            event.accept(new ItemStack(Blocks.POPLAR_PLANKS.value()));
            event.accept(new ItemStack(Blocks.POPLAR_WOOD.value()));
            event.accept(new ItemStack(Blocks.STRIPPED_POPLAR_LOG.value()));
            event.accept(new ItemStack(Blocks.POPLAR_LEAVES.value()));
        }
    }
}
