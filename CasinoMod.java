package com.casino.mod;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CasinoMod.MOD_ID)
public class CasinoMod {
    public static final String MOD_ID = "casino";

    public CasinoMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModRegistry.register(bus);
        ModNetwork.register();
        bus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(new CasinoEvents());
        MinecraftForge.EVENT_BUS.addListener(CasinoCommands::register);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModRegistry.SLOT_MACHINE_ITEM.get());
        }
    }
}
