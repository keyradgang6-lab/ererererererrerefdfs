package com.lastnecromancer.entity.summon;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.PathfinderMob;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.world.World;

public class SkeletonMinion extends PathfinderMob {
    public SkeletonMinion(EntityType<? extends PathfinderMob> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(EntityAttributes.MAX_HEALTH, 15.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.25)
            .add(EntityAttributes.ATTACK_DAMAGE, 4.0);
    }
}
