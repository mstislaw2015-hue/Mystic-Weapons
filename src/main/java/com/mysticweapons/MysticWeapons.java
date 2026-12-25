package com.mysticweapons;

import com.mysticweapons.registry.ModBlocks;
import com.mysticweapons.registry.ModItems;
import com.mysticweapons.registry.ModTabs;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MysticWeapons.MODID)
public final class MysticWeapons {
    public static final String MODID = "mysticweapons";

    public MysticWeapons(FMLJavaModLoadingContext context) {
        var bus = context.getModBusGroup();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModTabs.TABS.register(bus);
    }
}
