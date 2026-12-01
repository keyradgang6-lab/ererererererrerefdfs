package com.lastnecromancer.ability;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class BloodPactAbility extends Ability {
    public BloodPactAbility() {
        super("blood_pact", "Blood Pact", "Trade health for mana regeneration.", 0, 100, 5, Branch.BLOOD);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        int cost = 4 * level;
        player.damage(player.getWorld().getDamageSources().magic(player), cost);
        int manaGain = 10 * level;
        com.lastnecromancer.capability.PlayerData data = com.lastnecromancer.capability.PlayerDataManager.get(player);
        if (data != null) {
            data.addMana(manaGain);
            com.lastnecromancer.capability.PlayerDataManager.save(player, data);
        }
        player.sendMessage(Text.literal("Blood Pact: sacrificed " + cost + " HP for " + manaGain + " mana.").formatted(net.minecraft.ChatFormatting.RED), true);
    }
}
