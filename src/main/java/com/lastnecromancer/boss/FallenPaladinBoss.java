package com.lastnecromancer.boss;

import com.lastnecromancer.LastNecromancer;
import com.lastnecromancer.entity.summon.SkeletonMinion;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.attributes.DefaultAttributeContainer;
import net.minecraft.entity.ai.attributes.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class FallenPaladinBoss extends MobEntity {
    public static final EntityType<FallenPaladinBoss> TYPE = EntityType.Builder.create(FallenPaladinBoss::new, net.minecraft.entity.SpawnGroup.MONSTER)
        .dimensions(net.minecraft.entity.EntityDimensions.fixed(0.8f, 2.4f))
        .build(LastNecromancer.id("fallen_paladin"));

    public FallenPaladinBoss(EntityType<? extends MobEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
            .add(EntityAttributes.MAX_HEALTH, 400.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.22)
            .add(EntityAttributes.ATTACK_DAMAGE, 12.0);
    }

    @Override
    public void tick() {
        super.tick();
        if (getWorld().isClient) return;
        if (getTarget() != null) {
            BossManager.INSTANCE.updateBoss(this);
        }
    }

    @Override
    public void onDamaged(DamageSource source, float amount) {
        super.onDamaged(source, amount);
        if (getWorld() instanceof ServerWorld) {
            BossManager.INSTANCE.updateBoss(this);
        }
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        BossManager.INSTANCE.removeBoss(this);
        if (getWorld() instanceof ServerWorld sw) {
            PlayerEntity player = sw.getClosestPlayer(this, 20);
            if (player != null) {
                com.lastnecromancer.capability.PlayerData data = com.lastnecromancer.capability.PlayerDataManager.get(player);
                if (data != null) {
                    data.addXp(500);
                    data.addSouls(200);
                    com.lastnecromancer.capability.PlayerDataManager.save(player, data);
                }
                player.sendMessage(Text.literal("The Fallen Paladin has fallen! +500 XP, +200 Souls").formatted(net.minecraft.ChatFormatting.GREEN), true);
            }
        }
    }
}
