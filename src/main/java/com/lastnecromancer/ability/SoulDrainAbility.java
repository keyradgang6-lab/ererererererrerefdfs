package com.lastnecromancer.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class SoulDrainAbility extends Ability {
    public SoulDrainAbility() {
        super("soul_drain", "Soul Drain", "Drains life from an enemy to restore mana.", 15, 40, 5, Branch.DARK_MAGIC);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        World world = player.getWorld();
        LivingEntity target = world.getClosestLivingEntity(player.getBoundingBox().expand(10), player);
        if (target != null) {
            int heal = 4 + level;
            target.damage(world.getDamageSources().magic(player), 6 + level * 2);
            player.heal(heal);
            player.sendMessage(Text.literal("You drain " + heal + " life from " + target.getName().getString() + ".").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
        } else {
            player.sendMessage(Text.literal("No target in range.").formatted(net.minecraft.ChatFormatting.GRAY), true);
        }
    }
}
