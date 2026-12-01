package com.lastnecromancer.event;

import com.lastnecromancer.capability.PlayerData;
import com.lastnecromancer.capability.PlayerDataManager;
import com.lastnecromancer.quest.QuestManager;
import net.fabricmc.fabric.api.event.entity.EntityDeathCallbacks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class ModEvents {
    public static void register() {
        EntityDeathCallbacks.EVENT.register((world, entity, source) -> {
            if (world.isClient) return;
            if (entity instanceof LivingEntity living && !(entity instanceof PlayerEntity)) {
                PlayerEntity killer = world.getClosestPlayer(entity.getX(), entity.getY(), entity.getZ(), 16, false);
                if (killer instanceof ServerPlayerEntity player) {
                    PlayerData data = PlayerDataManager.get(player);
                    int xp = 10 + (int) (entity.getHealth() * 2);
                    int souls = 1 + (int) (entity.getHealth() / 5);
                    if (data != null) {
                        data.addXp(xp);
                        data.addSouls(souls);
                        PlayerDataManager.save(player, data);
                        player.sendMessage(Text.literal("+" + xp + " XP  +" + souls + " Souls").formatted(net.minecraft.ChatFormatting.YELLOW), true);
                    }
                    // spawn experience orb
                    ExperienceOrbEntity orb = new ExperienceOrbEntity(world, entity.getX(), entity.getY(), entity.getZ(), Math.max(1, xp / 10));
                    world.spawnEntity(orb);
                }
            }
        });
    }
}
