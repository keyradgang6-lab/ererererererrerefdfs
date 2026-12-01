package com.lastnecromancer.capability;

import net.minecraft.nbt.CompoundTag;

public class PlayerData {
    public static final int MAX_LEVEL = 100;
    public static final int BASE_MAX_MANA = 100;
    public static final int BASE_MAX_HEALTH = 20;

    private int level = 1;
    private long xp = 0;
    private int skillPoints = 0;
    private int abilityPoints = 0;
    private int mana = BASE_MAX_MANA;
    private int maxMana = BASE_MAX_MANA;
    private long souls = 0;
    private int summoningCapacity = 3;
    private int currentSummons = 0;
    private int darkMagicMastery = 0;

    private int summonerLevel = 0;
    private int darkMagicLevel = 0;
    private int soulMasterLevel = 0;
    private int bloodLevel = 0;
    private int lichLevel = 0;

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public long getXp() { return xp; }
    public void setXp(long xp) { this.xp = xp; }

    public long getXpForNextLevel() {
        return (long) (level * level * 100);
    }

    public int getSkillPoints() { return skillPoints; }
    public void setSkillPoints(int skillPoints) { this.skillPoints = skillPoints; }
    public void addSkillPoints(int points) { this.skillPoints += points; }

    public int getAbilityPoints() { return abilityPoints; }
    public void setAbilityPoints(int abilityPoints) { this.abilityPoints = abilityPoints; }
    public void addAbilityPoints(int points) { this.abilityPoints += points; }

    public int getMana() { return mana; }
    public void setMana(int mana) { this.mana = Math.max(0, Math.min(mana, maxMana)); }
    public void addMana(int amount) { setMana(this.mana + amount); }

    public int getMaxMana() { return maxMana; }
    public void setMaxMana(int maxMana) { this.maxMana = maxMana; }

    public long getSouls() { return souls; }
    public void setSouls(long souls) { this.souls = souls; }
    public void addSouls(long amount) { this.souls += amount; }

    public int getSummoningCapacity() { return summoningCapacity; }
    public void setSummoningCapacity(int capacity) { this.summoningCapacity = capacity; }
    public void addSummoningCapacity(int amount) { this.summoningCapacity += amount; }

    public int getCurrentSummons() { return currentSummons; }
    public void setCurrentSummons(int count) { this.currentSummons = count; }
    public void addCurrentSummons(int delta) { this.currentSummons = Math.max(0, this.currentSummons + delta); }

    public int getDarkMagicMastery() { return darkMagicMastery; }
    public void setDarkMagicMastery(int mastery) { this.darkMagicMastery = mastery; }
    public void addDarkMagicMastery(int amount) { this.darkMagicMastery += amount; }

    public int getSummonerLevel() { return summonerLevel; }
    public void setSummonerLevel(int lvl) { this.summonerLevel = lvl; }
    public int getDarkMagicLevel() { return darkMagicLevel; }
    public void setDarkMagicLevel(int lvl) { this.darkMagicLevel = lvl; }
    public int getSoulMasterLevel() { return soulMasterLevel; }
    public void setSoulMasterLevel(int lvl) { this.soulMasterLevel = lvl; }
    public int getBloodLevel() { return bloodLevel; }
    public void setBloodLevel(int lvl) { this.bloodLevel = lvl; }
    public int getLichLevel() { return lichLevel; }
    public void setLichLevel(int lvl) { this.lichLevel = lvl; }

    public boolean addXp(long amount) {
        this.xp += amount;
        boolean leveled = false;
        while (level < MAX_LEVEL && xp >= getXpForNextLevel()) {
            levelUp();
            leveled = true;
        }
        return leveled;
    }

    private void levelUp() {
        level++;
        skillPoints++;
        abilityPoints++;
        maxMana += 10;
        mana = maxMana;
        if (level % 5 == 0) {
            summoningCapacity++;
        }
        if (level % 10 == 0) {
            addDarkMagicMastery(1);
        }
    }

    public boolean canAffordMana(int cost) {
        return mana >= cost;
    }

    public void spendMana(int cost) {
        setMana(mana - cost);
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("level", level);
        tag.putLong("xp", xp);
        tag.putInt("skill_points", skillPoints);
        tag.putInt("ability_points", abilityPoints);
        tag.putInt("mana", mana);
        tag.putInt("max_mana", maxMana);
        tag.putLong("souls", souls);
        tag.putInt("summoning_capacity", summoningCapacity);
        tag.putInt("current_summons", currentSummons);
        tag.putInt("dark_magic_mastery", darkMagicMastery);
        tag.putInt("summoner_level", summonerLevel);
        tag.putInt("dark_magic_level", darkMagicLevel);
        tag.putInt("soul_master_level", soulMasterLevel);
        tag.putInt("blood_level", bloodLevel);
        tag.putInt("lich_level", lichLevel);
        return tag;
    }

    public void deserializeNBT(CompoundTag tag) {
        level = tag.getInt("level");
        xp = tag.getLong("xp");
        skillPoints = tag.getInt("skill_points");
        abilityPoints = tag.getInt("ability_points");
        mana = tag.getInt("mana");
        maxMana = tag.getInt("max_mana");
        souls = tag.getLong("souls");
        summoningCapacity = tag.getInt("summoning_capacity");
        currentSummons = tag.getInt("current_summons");
        darkMagicMastery = tag.getInt("dark_magic_mastery");
        summonerLevel = tag.getInt("summoner_level");
        darkMagicLevel = tag.getInt("dark_magic_level");
        soulMasterLevel = tag.getInt("soul_master_level");
        bloodLevel = tag.getInt("blood_level");
        lichLevel = tag.getInt("lich_level");
    }
}
