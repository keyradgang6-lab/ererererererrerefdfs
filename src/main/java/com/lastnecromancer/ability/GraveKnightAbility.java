package com.lastnecromancer.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class GraveKnightAbility extends Ability {
    public GraveKnightAbility() {
        super("grave_knight", "Grave Knight", "Summon an elite undead knight.", 50, 120, 3, Branch.SUMMONER);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        player.sendMessage(Text.literal("A Grave Knight answers your call!").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
    }
}
