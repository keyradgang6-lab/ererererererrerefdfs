package com.lastnecromancer.ability;

import com.lastnecromancer.capability.PlayerDataManager;
import com.lastnecromancer.entity.summon.SkeletonMinion;
import com.lastnecromancer.ModEntities;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class RaiseSkeletonAbility extends Ability {
    public RaiseSkeletonAbility() {
        super("raise_skeleton", "Raise Skeleton", "Summon a skeleton minion to fight for you.", 25, 60, 5, Branch.SUMMONER);
    }

    @Override
    public void onUse(PlayerEntity player, int level) {
        World world = player.getWorld();
        if (!(world instanceof ServerWorld)) return;
        ServerPlayerEntity splayer = (ServerPlayerEntity) player;
        PlayerDataManager data = null;
        // check capacity
        com.lastnecromancer.capability.PlayerData pd = com.lastnecromancer.capability.PlayerDataManager.get(player);
        if (pd.getCurrentSummons() >= pd.getSummoningCapacity()) {
            player.sendMessage(Text.literal("Summoning capacity full!").formatted(net.minecraft.ChatFormatting.RED), true);
            return;
        }
        SkeletonMinion skeleton = new SkeletonMinion(ModEntities.SKELETON_MINION, (ServerWorld) world);
        skeleton.refreshPositionAndAngles(player.getX(), player.getY(), player.getZ(), player.getYaw(), player.getPitch());
        skeleton.initialize((ServerWorld) world, world.getLightLevel(), SpawnReason.MOB, null, null);
        ((ServerWorld) world).spawnEntityAndAdd(skeleton);
        pd.addCurrentSummons(1);
        com.lastnecromancer.capability.PlayerDataManager.save(player, pd);
        player.sendMessage(Text.literal("A skeleton rises from the grave!").formatted(net.minecraft.ChatFormatting.DARK_PURPLE), true);
    }
}
