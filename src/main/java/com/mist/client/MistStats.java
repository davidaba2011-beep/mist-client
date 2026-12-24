package com.mist.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public final class MistStats {
    private MistStats() {}

    public static String getPing(MinecraftClient client) {
        if (client.player == null || client.getNetworkHandler() == null) return "--";
        PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
        return entry == null ? "--" : Integer.toString(entry.getLatency()) + " ms";
    }
}
