package com.lastnecromancer;

import com.lastnecromancer.client.LastNecromancerClient;
import com.lastnecromancer.block.ModBlocks;
import com.lastnecromancer.entity.ModEntities;
import com.lastnecromancer.item.ModItems;
import com.lastnecromancer.particle.ModParticles;
import com.lastnecromancer.capability.PlayerDataManager;
import com.lastnecromancer.network.PlayerDataSyncPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.network.ServerSideConnectionEvents;
import net.fabricmc.fabric.api.network.ServerPlayConnectionEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LastNecromancer implements ModInitializer {
    public static final String MOD_ID = "thelastnecromancer";
    public static final String MOD_NAME = "The Last Necromancer";
    public static final String MOD_VERSION = "1.0.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.register();
        ModBlocks.register();
        ModEntities.register();
        ModParticles.register();
        PlayerDataManager.registerEvents();
        PlayerDataSyncPacket.register();
        ModEvents.register();
        LastNecromancerClient.init();

        LOGGER.info("{} v{} initialized!", MOD_NAME, MOD_VERSION);
    }

    public static String id(String path) {
        return MOD_ID + ":" + path;
    }
}
