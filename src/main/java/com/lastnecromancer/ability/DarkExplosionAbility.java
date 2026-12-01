package com.lastnecromancer.ability;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class DarkExplosionAbility extends Ability {
    public DarkExplosionAbility() {
        super("dark_explosion", "Dark Explosion", "Explode shadows around you.", 30, 80, 5, Branch.DARK_MAGIC);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        World world = player.getWorld();
        world.getEntitiesByClass(net.minecraft.entity.LivingEntity.class,
            player.getBoundingBox().expand(8), e -> e != player && e.isAlive()).forEach(e -> {
                e.damage(world.getDamageSources().magic(player), 6 + level * 2);
            });
        player.sendMessage(Text.literal("Dark explosion deals " + (6 + level * 2) + " damage in a radius.").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
    }
}
