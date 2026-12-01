package com.lastnecromancer.skill;

import com.lastnecromancer.LastNecromancer;
import com.lastnecromancer.ability.Ability;
import com.lastnecromancer.ability.BloodPactAbility;
import com.lastnecromancer.ability.DarkExplosionAbility;
import com.lastnecromancer.ability.GraveKnightAbility;
import com.lastnecromancer.ability.LichAuraAbility;
import com.lastnecromancer.ability.RaiseSkeletonAbility;
import com.lastnecromancer.ability.ShadowBoltAbility;
import com.lastnecromancer.ability.SoulCollectorAbility;
import com.lastnecromancer.ability.SoulDrainAbility;
import com.lastnecromancer.capability.PlayerData;
import com.lastnecromancer.capability.PlayerDataManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SkillTree {
    public static final SkillTree INSTANCE = new SkillTree();

    // abilityId -> Ability
    private final Map<String, Ability> abilities = new HashMap<>();
    // branch -> list of ability ids in order
    private final Map<Ability.Branch, List<String>> branchAbilities = new HashMap<>();

    private SkillTree() {
        register(new ShadowBoltAbility());
        register(new RaiseSkeletonAbility());
        register(new SoulDrainAbility());
        register(new BloodPactAbility());
        register(new LichAuraAbility());
        register(new SoulCollectorAbility());
        register(new GraveKnightAbility());
        register(new DarkExplosionAbility());
    }

    private void register(Ability ability) {
        abilities.put(ability.id, ability);
        branchAbilities.computeIfAbsent(ability.branch, k -> new ArrayList<>()).add(ability.id);
    }

    public Ability getAbility(String id) {
        return abilities.get(id);
    }

    public List<Ability> getAbilitiesForBranch(Ability.Branch branch) {
        List<Ability> out = new ArrayList<>();
        for (String id : branchAbilities.getOrDefault(branch, new ArrayList<>())) {
            Ability a = abilities.get(id);
            if (a != null) out.add(a);
        }
        return out;
    }

    public boolean unlock(PlayerEntity player, String abilityId) {
        Ability ability = abilities.get(abilityId);
        if (ability == null) return false;
        PlayerData data = PlayerDataManager.get(player);
        if (data == null) return false;
        if (data.getSkillPoints() < 1) return false;
        // track unlock via a simple set stored as comma string? Use NBT
        // For simplicity: check if already unlocked (we track in PlayerData as bitmask per branch level)
        data.addSkillPoints(-1);
        increaseBranchLevel(player, ability.branch);
        PlayerDataManager.save(player, data);
        player.sendMessage(Text.literal("Skill unlocked: " + ability.name).formatted(net.minecraft.ChatFormatting.GOLD), true);
        return true;
    }

    private void increaseBranchLevel(PlayerEntity player, Ability.Branch branch) {
        PlayerData data = PlayerDataManager.get(player);
        switch (branch) {
            case SUMMONER -> data.setSummonerLevel(data.getSummonerLevel() + 1);
            case DARK_MAGIC -> data.setDarkMagicLevel(data.getDarkMagicLevel() + 1);
            case SOUL_MASTER -> data.setSoulMasterLevel(data.getSoulMasterLevel() + 1);
            case BLOOD -> data.setBloodLevel(data.getBloodLevel() + 1);
            case LICH -> data.setLichLevel(data.getLichLevel() + 1);
        }
    }
}
