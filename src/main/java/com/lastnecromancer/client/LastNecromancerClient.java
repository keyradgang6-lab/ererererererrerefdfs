package com.lastnecromancer.client;

import com.lastnecromancer.event.ClientEvents;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;

public class LastNecromancerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientEvents.register();
    }

    public static void init() {
    }
}
