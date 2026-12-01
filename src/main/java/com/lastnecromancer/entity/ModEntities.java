package com.lastnecromancer.entity;

import com.lastnecromancer.LastNecromancer;
import com.lastnecromancer.boss.FallenPaladinBoss;
import com.lastnecromancer.entity.summon.SkeletonMinion;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModEntities {
    public static final EntityType<SkeletonMinion> SKELETON_MINION = Registry.register(Registries.ENTITY_TYPE,
        LastNecromancer.id("skeleton_minion"),
        EntityType.Builder.create(SkeletonMinion::new, SpawnGroup.CREATURE)
            .dimensions(EntityDimensions.fixed(0.6f, 1.9f))
            .build());

    public static final EntityType<FallenPaladinBoss> FALLEN_PALADIN = Registry.register(Registries.ENTITY_TYPE,
        LastNecromancer.id("fallen_paladin"),
        FallenPaladinBoss.TYPE);

    public static void register() {
    }
}
