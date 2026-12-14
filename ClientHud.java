package com.casino.mod;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CasinoMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientHud {

    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("casino_money", (gui, graphics, partialTick, screenWidth, screenHeight) -> {
            String text = "Деньги: " + ClientMoney.amount + " руб.";
            // Левый нижний угол экрана
            graphics.drawString(gui.getFont(), text, 6, screenHeight - 20, 0xFFD700, true);
        });
    }
}
