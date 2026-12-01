package com.lastnecromancer.ability;

import com.lastnecromancer.capability.PlayerDataManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class ShadowBoltAbility extends Ability {
    public ShadowBoltAbility() {
        super("shadow_bolt", "Shadow Bolt", "Hurl a bolt of shadow damage.", 10, 20, 5, Branch.DARK_MAGIC);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        World world = player.getWorld();
        if (world.isClient) return;
        // Find nearest living entity target
        LivingEntity target = world.getClosestLivingEntity(player.getBoundingBox().expand(16), player);
        if (target != null) {
            int damage = 4 + level * 2;
            target.damage(world.getDamageSources().magic(player), damage);
            player.sendMessage(Text.literal("Shadow Bolt strikes " + target.getName().getString() + " for " + damage + " damage!").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
        } else {
            player.sendMessage(Text.literal("No target in range.").formatted(net.minecraft.ChatFormatting.GRAY), true);
        }
    }
}
