package com.nuclearchemistry;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(NuclearChemistry.MODID)
public class NuclearChemistry {
    public static final String MODID = "nuclearchemistry";

    public NuclearChemistry(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModTabs.TABS.register(modBus);
    }
}
