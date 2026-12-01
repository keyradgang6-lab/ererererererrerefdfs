package com.lastnecromancer.event;

import com.lastnecromancer.LastNecromancer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;

public class ClientEvents {
    private static boolean cinematicShown = false;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ClientPlayerEntity player = client.player;
            if (player == null || cinematicShown) return;
            cinematicShown = true;
            showIntro(client);
        });
    }

    private static void showIntro(MinecraftClient client) {
        ClientPlayerEntity p = client.player;
        if (p == null) return;
        p.sendMessage(Text.literal("=== THE LAST NECROMANCER ===").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), false);
        p.sendMessage(Text.literal("Long ago, seven ancient kingdoms were protected by powerful guardians.").formatted(net.minecraft.ChatFormatting.GRAY), false);
        p.sendMessage(Text.literal("Beneath the world existed THE ETERNAL KING, who controlled death itself.").formatted(net.minecraft.ChatFormatting.GRAY), false);
        p.sendMessage(Text.literal("The Order of Dawn feared this entity and hunted all necromancers.").formatted(net.minecraft.ChatFormatting.GRAY), false);
        p.sendMessage(Text.literal("One night, they attacked your village. Everything was destroyed.").formatted(net.minecraft.ChatFormatting.RED), false);
        p.sendMessage(Text.literal("You were killed... but death refused to claim you.").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), false);
        p.sendMessage(Text.literal("'You were supposed to die. Yet death has refused to claim you.'").formatted(net.minecraft.ChatFormatting.ITALIC), false);
        p.sendMessage(Text.literal("'Rise, forgotten one. Now take control of death itself.'").formatted(net.minecraft.ChatFormatting.ITALIC), false);
        p.sendMessage(Text.literal("You awaken in a ruined underground crypt.").formatted(net.minecraft.ChatFormatting.GRAY), false);
        p.sendMessage(Text.literal("The journey of the LAST NECROMANCER begins.").formatted(net.minecraft.ChatFormatting.GOLD), false);
    }
}
