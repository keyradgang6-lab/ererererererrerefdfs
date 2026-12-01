package com.lastnecromancer.block;

import com.lastnecromancer.LastNecromancer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSettings;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModBlocks {
    public static final Block SOUL_ALTAR = Registry.register(Registries.BLOCK, LastNecromancer.id("soul_altar"),
        new Block(BlockSettings.create().strength(2.0f).requiresTool()));
    public static final Block SUMMONING_ALTAR = Registry.register(Registries.BLOCK, LastNecromancer.id("summoning_altar"),
        new Block(BlockSettings.create().strength(2.0f).requiresTool()));
    public static final Block DARK_STONE = Registry.register(Registries.BLOCK, LastNecromancer.id("dark_stone"),
        new Block(BlockSettings.create().strength(1.5f)));

    public static void register() {
    }
}
