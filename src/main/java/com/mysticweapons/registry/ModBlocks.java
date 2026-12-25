package com.mysticweapons.registry;

import com.mysticweapons.MysticWeapons;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MysticWeapons.MODID);

    public static final RegistryObject<Block> MACE_STAND = stand("mace_stand");
    public static final RegistryObject<Block> SWORD_STAND = stand("sword_stand");

    private static RegistryObject<Block> stand(String name) {
        return BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of()
                .setId(BLOCKS.key(name))
                .mapColor(MapColor.COLOR_BLACK)
                .strength(-1.0F, 3600000.0F)
                .lightLevel(state -> 7)
                .noOcclusion()));
    }

    private ModBlocks() {}
}
