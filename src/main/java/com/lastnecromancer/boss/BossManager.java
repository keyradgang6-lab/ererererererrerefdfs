package com.lastnecromancer.boss;

import com.lastnecromancer.LastNecromancer;
import net.fabricmc.fabric.api.client.screen.Screen;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BossManager {
    public static final BossManager INSTANCE = new BossManager();
    private final Map<UUID, BossBar> bossBars = new HashMap<>();

    public void spawnBoss(LivingEntity boss, String name, float maxHealth) {
        ServerBossBar bar = new ServerBossBar(Text.literal(name), BossBar.Color.PURPLE, BossBar.Style.NOTCHED_6);
        bar.setMaxValue(maxHealth);
        bar.setValue(boss.getHealth());
        bossBars.put(boss.getUuid(), bar);
    }

    public void updateBoss(LivingEntity boss) {
        BossBar bar = bossBars.get(boss.getUuid());
        if (bar != null) {
            bar.setValue(boss.getHealth());
        }
    }

    public void addPlayer(LivingEntity boss, ServerPlayerEntity player) {
        BossBar bar = bossBars.get(boss.getUuid());
        if (bar != null) bar.addPlayer(player);
    }

    public void removeBoss(LivingEntity boss) {
        BossBar bar = bossBars.remove(boss.getUuid());
        if (bar != null) bar.clearPlayers();
    }

    public static Identifier id(String path) {
        return new Identifier(LastNecromancer.MOD_ID, path);
    }
}
