package com.casino.mod;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRegistry {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CasinoMod.MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CasinoMod.MOD_ID);

    public static final RegistryObject<Block> SLOT_MACHINE =
            BLOCKS.register("slot_machine", SlotMachineBlock::new);
    public static final RegistryObject<Item> SLOT_MACHINE_ITEM =
            ITEMS.register("slot_machine", () -> new BlockItem(SLOT_MACHINE.get(), new Item.Properties()));

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}
