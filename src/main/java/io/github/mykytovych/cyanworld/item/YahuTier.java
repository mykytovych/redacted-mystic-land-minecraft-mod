package io.github.mykytovych.cyanworld.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class YahuTier implements Tier {
    public static final YahuTier INSTANCE = new YahuTier();

    @Override public int getUses() { return 1067; }               // strength of the tool
    @Override public float getSpeed() { return 9.0F; }            // speed of the tool
    @Override public float getAttackDamageBonus() { return 4.0F; }
    @Override public int getEnchantmentValue() { return 10; }     
    @Override public TagKey<Block> getIncorrectBlocksForDrops() {
        return BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
    }
    @Override public Ingredient getRepairIngredient() {
        return Ingredient.of(ModItems.CYAN_ORE_SHARD);
    }
}