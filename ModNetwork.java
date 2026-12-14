package com.casino.mod;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.Supplier;

public class ModNetwork {
    private static final String PROTOCOL = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(CasinoMod.MOD_ID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals
    );

    public static void register() {
        CHANNEL.registerMessage(0, SyncMoneyPacket.class,
                SyncMoneyPacket::encode, SyncMoneyPacket::new, SyncMoneyPacket::handle);
    }

    public static class SyncMoneyPacket {
        private final int amount;

        public SyncMoneyPacket(int amount) {
            this.amount = amount;
        }

        public SyncMoneyPacket(FriendlyByteBuf buf) {
            this.amount = buf.readInt();
        }

        public void encode(FriendlyByteBuf buf) {
            buf.writeInt(amount);
        }

        public void handle(Supplier<NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> ClientMoney.amount = this.amount);
            ctx.get().setPacketHandled(true);
        }
    }
}
