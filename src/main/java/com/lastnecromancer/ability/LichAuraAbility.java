package com.lastnecromancer.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class LichAuraAbility extends Ability {
    public LichAuraAbility() {
        super("lich_aura", "Lich Aura", "Passive aura that weakens nearby enemies.", 0, 0, 5, Branch.LICH);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        player.sendMessage(Text.literal("Lich Aura active - enemies nearby are weakened.").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
    }
}
