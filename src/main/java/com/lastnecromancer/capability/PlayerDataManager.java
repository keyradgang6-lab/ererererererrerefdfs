package com.lastnecromancer.capability;

import net.fabricmc.fabric.api.network.ServerPlayConnectionEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.network.ServerPlayerEntity;

public class PlayerDataManager {
    public static final String NBT_KEY = "lastnecromancer_player_data";

    public static PlayerData get(PlayerEntity player) {
        return getOrCreate(player);
    }

    private static PlayerData getOrCreate(PlayerEntity player) {
        CompoundTag tag = player.getPersistentData();
        if (!tag.contains(NBT_KEY)) {
            tag.put(NBT_KEY, new PlayerData().serializeNBT());
        }
        PlayerData data = new PlayerData();
        data.deserializeNBT(tag.getCompound(NBT_KEY));
        return data;
    }

    public static void save(PlayerEntity player, PlayerData data) {
        CompoundTag tag = player.getPersistentData();
        tag.put(NBT_KEY, data.serializeNBT());
    }

    public static void registerEvents() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.player();
            PlayerData data = getOrCreate(player);
            data.setMana(data.getMaxMana());
            save(player, data);
        });
    }
}
