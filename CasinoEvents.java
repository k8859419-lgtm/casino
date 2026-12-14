package com.casino.mod;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CasinoEvents {

    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        if (!player.getPersistentData().getBoolean(Economy.INIT_KEY)) {
            player.getPersistentData().putBoolean(Economy.INIT_KEY, true);
            Economy.set(player, Economy.START_MONEY);
            spawnCasino(player);
        }
        Economy.sync(player);
    }

    private void spawnCasino(ServerPlayer player) {
        ServerLevel level = (ServerLevel) player.level;
        int ox = player.getBlockX() + 8;
        int oz = player.getBlockZ() - 10;
        int oy = level.getHeight(Heightmap.Types.WORLD_SURFACE, ox, oz);

        CasinoBuilder.build(level, new BlockPos(ox, oy, oz));
        player.teleportTo(level, ox - 2.5, oy, oz + 10.5, player.getYRot(), player.getXRot());
    }

    @SubscribeEvent
    public void onClone(PlayerEvent.Clone event) {
        if (!(event.getEntity() instanceof ServerPlayer newPlayer)) return;
        var oldData = event.getOriginal().getPersistentData();
        newPlayer.getPersistentData().putInt(Economy.KEY, oldData.getInt(Economy.KEY));
        newPlayer.getPersistentData().putBoolean(Economy.INIT_KEY, oldData.getBoolean(Economy.INIT_KEY));
    }

    @SubscribeEvent
    public void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            Economy.sync(player);
        }
    }
}
