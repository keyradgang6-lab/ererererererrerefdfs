package com.lastnecromancer.network;

import com.lastnecromancer.LastNecromancer;
import com.lastnecromancer.capability.PlayerData;
import com.lastnecromancer.capability.PlayerDataManager;
import net.fabricmc.fabric.api.network.ServerSideConnectionEvents;
import net.fabricmc.fabric.api.network.PacketSender;
import net.fabricmc.fabric.api.network.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.nbt.CompoundTag;

public class PlayerDataSyncPacket {
    public static final String CHANNEL = LastNecromancer.id("player_data_sync");

    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(CHANNEL, (server, player, handler, buf, responseSender) -> {
            CompoundTag tag = buf.readNbt();
            PlayerData data = new PlayerData();
            data.deserializeNBT(tag);
            PlayerDataManager.save(player, data);
        });
    }

    public static void send(PlayerData data) {
        // Client sync handled by server sending to player on join
    }

    public static void sync(ServerPlayerEntity player, PlayerData data) {
        PacketByteBuf buf = new PacketByteBuf(net.minecraft.network.PacketByteBufs.empty());
        buf.writeNbt(data.serializeNBT());
        ServerPlayNetworking.send(player, CHANNEL, buf);
    }
}
