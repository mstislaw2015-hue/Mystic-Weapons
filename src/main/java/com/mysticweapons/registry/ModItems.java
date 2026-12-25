package com.mysticweapons.registry;

import com.mysticweapons.MysticWeapons;
import com.mysticweapons.item.LoreItem;
import com.mysticweapons.item.MysticMaceItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MysticWeapons.MODID);

    public static final RegistryObject<Item> MYSTIC_MACE = ITEMS.register("mystic_mace",
            () -> new MysticMaceItem(new Item.Properties()
                    .setId(ITEMS.key("mystic_mace"))
                    .rarity(Rarity.EPIC)
                    .durability(2000)
                    .fireResistant()
                    .enchantable(15)
                    .component(DataComponents.TOOL, MaceItem.createToolProperties())
                    .attributes(MaceItem.createAttributes())));

    public static final RegistryObject<Item> MYSTIC_SWORD = ITEMS.register("mystic_sword",
            () -> new LoreItem(new Item.Properties()
                    .setId(ITEMS.key("mystic_sword"))
                    .rarity(Rarity.EPIC)
                    .fireResistant()
                    .sword(ToolMaterial.NETHERITE, 3.0F, -2.4F)));

    public static final RegistryObject<Item> MACE_KEY = key("mace_key");
    public static final RegistryObject<Item> SWORD_KEY = key("sword_key");

    public static final RegistryObject<Item> MACE_STAND = stand("mace_stand", ModBlocks.MACE_STAND);
    public static final RegistryObject<Item> SWORD_STAND = stand("sword_stand", ModBlocks.SWORD_STAND);

    private static RegistryObject<Item> key(String name) {
        return ITEMS.register(name, () -> new LoreItem(new Item.Properties()
                .setId(ITEMS.key(name))
                .rarity(Rarity.RARE)
                .stacksTo(1)
                .fireResistant()));
    }

    private static RegistryObject<Item> stand(String name, RegistryObject<Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()
                .setId(ITEMS.key(name))
                .useBlockDescriptionPrefix()));
    }

    private ModItems() {}
}
