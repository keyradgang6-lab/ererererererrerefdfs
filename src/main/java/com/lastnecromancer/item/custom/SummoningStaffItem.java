package com.lastnecromancer.item.custom;

import com.lastnecromancer.capability.PlayerData;
import com.lastnecromancer.capability.PlayerDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TooltipComponent;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class SummoningStaffItem extends Item {
    public SummoningStaffItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, net.minecraft.entity.LivingEntity user) {
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            PlayerData data = PlayerDataManager.get(player);
            if (data.canAffordMana(25)) {
                data.spendMana(25);
                PlayerDataManager.save(player, data);
                player.sendMessage(Text.literal("Raise Skeleton!").formatted(ChatFormatting.DARK_PURPLE), true);
            } else {
                player.sendMessage(Text.literal("Not enough mana!").formatted(ChatFormatting.RED), true);
            }
        }
        return stack;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipComponent tooltip, java.util.function.Consumer<Text> consumer) {
        consumer.accept(Text.literal("Raise Skeleton - Costs 25 mana").formatted(ChatFormatting.DARK_PURPLE));
        super.appendTooltip(stack, tooltip, consumer);
    }
}
