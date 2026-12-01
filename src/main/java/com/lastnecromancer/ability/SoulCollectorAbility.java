package com.lastnecromancer.ability;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class SoulCollectorAbility extends Ability {
    public SoulCollectorAbility() {
        super("soul_collector", "Soul Collector", "Increase soul gains from defeated enemies.", 0, 0, 5, Branch.SOUL_MASTER);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        player.sendMessage(Text.literal("Soul Collector: soul gains increased by " + (level * 25) + "%.").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
    }
}
