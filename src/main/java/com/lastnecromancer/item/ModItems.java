package com.lastnecromancer.item;

import com.lastnecromancer.LastNecromancer;
import com.lastnecromancer.item.custom.BoneStaffItem;
import com.lastnecromancer.item.custom.SummoningStaffItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Item.Settings;
import net.minecraft.item.Rarity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
    public static final Item BONE_STAFF = Registry.register(Registries.ITEM, LastNecromancer.id("bone_staff"),
        new BoneStaffItem(new Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item SUMMONING_STAFF = Registry.register(Registries.ITEM, LastNecromancer.id("summoning_staff"),
        new SummoningStaffItem(new Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item DEATH_SCYTHE = Registry.register(Registries.ITEM, LastNecromancer.id("death_scythe"),
        new Item(new Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item ANCIENT_GRIMOIRE = Registry.register(Registries.ITEM, LastNecromancer.id("ancient_grimoire"),
        new Item(new Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item LICH_WAND = Registry.register(Registries.ITEM, LastNecromancer.id("lich_wand"),
        new Item(new Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item VOID_SCEPTER = Registry.register(Registries.ITEM, LastNecromancer.id("void_scepter"),
        new Item(new Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item SOUL_SHARD = Registry.register(Registries.ITEM, LastNecromancer.id("soul_shard"),
        new Item(new Settings().maxCount(64).rarity(Rarity.UNCOMMON)));
    public static final Item DARK_ESSENCE = Registry.register(Registries.ITEM, LastNecromancer.id("dark_essence"),
        new Item(new Settings().maxCount(64).rarity(Rarity.UNCOMMON)));

    public static void register() {
    }
}
