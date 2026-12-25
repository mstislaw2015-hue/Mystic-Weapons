package com.mysticweapons.registry;

import com.mysticweapons.MysticWeapons;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MysticWeapons.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mysticweapons"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.MYSTIC_SWORD.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.MYSTIC_MACE.get());
                        output.accept(ModItems.MYSTIC_SWORD.get());
                        output.accept(ModItems.MACE_KEY.get());
                        output.accept(ModItems.SWORD_KEY.get());
                        output.accept(ModItems.MACE_STAND.get());
                        output.accept(ModItems.SWORD_STAND.get());
                    })
                    .build());

    private ModTabs() {}
}
