package com.lastnecromancer.ability;

import com.lastnecromancer.capability.PlayerData;
import com.lastnecromancer.capability.PlayerDataManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class Ability {
    public final String id;
    public final String name;
    public final String description;
    public final int manaCost;
    public final int cooldownTicks;
    public final int maxLevel;
    public final Branch branch;

    private final Map<UUID, Long> cooldowns = new HashMap<>();

    public Ability(String id, String name, String description, int manaCost, int cooldownTicks, int maxLevel, Branch branch) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.manaCost = manaCost;
        this.cooldownTicks = cooldownTicks;
        this.maxLevel = maxLevel;
        this.branch = branch;
    }

    public boolean canUse(PlayerEntity player, int level) {
        if (!(player instanceof ServerPlayerEntity)) return false;
        PlayerData data = PlayerDataManager.get(player);
        if (data == null) return false;
        if (!data.canAffordMana(manaCost * level)) return false;
        long last = cooldowns.getOrDefault(player.getUuid(), 0L);
        if (player.getWorld().getTime() < last) return false;
        return true;
    }

    public void use(PlayerEntity player, int level) {
        if (!(player instanceof ServerPlayerEntity)) return;
        PlayerData data = PlayerDataManager.get(player);
        if (data == null) return;
        data.spendMana(manaCost * level);
        PlayerDataManager.save(player, data);
        cooldowns.put(player.getUuid(), player.getWorld().getTime() + cooldownTicks);
        player.sendMessage(Text.literal("Used " + name).formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
        onUse(player, level);
    }

    public int getCooldownRemaining(PlayerEntity player) {
        long last = cooldowns.getOrDefault(player.getUuid(), 0L);
        long rem = last - player.getWorld().getTime();
        return rem > 0 ? (int) rem : 0;
    }

    public abstract void onUse(PlayerEntity player, int level);

    public enum Branch {
        SUMMONER, DARK_MAGIC, SOUL_MASTER, BLOOD, LICH
    }
}
