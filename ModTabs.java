package com.nuclearchemistry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NuclearChemistry.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.nuclearchemistry"))
                    .icon(() -> new ItemStack(ModItems.URANIUM_INGOT.get()))
                    .displayItems((params, out) -> {
                        out.accept(ModItems.URANIUM_ORE.get());
                        out.accept(ModItems.LEAD_ORE.get());
                        out.accept(ModItems.URANIUM_BLOCK.get());
                        out.accept(ModItems.LEAD_BLOCK.get());
                        out.accept(ModItems.RAW_URANIUM.get());
                        out.accept(ModItems.RAW_LEAD.get());
                        out.accept(ModItems.URANIUM_INGOT.get());
                        out.accept(ModItems.LEAD_INGOT.get());
                    })
                    .build());
}
