package io.github.mykytovych.cyanworld.item;

import io.github.mykytovych.cyanworld.CyanWorld;
import io.github.mykytovych.cyanworld.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;

public class ModItems {
        public static final ResourceKey<CreativeModeTab> TAB_KEY = ResourceKey.create(
                BuiltInRegistries.CREATIVE_MODE_TAB.key(), CyanWorld.id("item_group"));

        public static final CreativeModeTab TAB = FabricItemGroup.builder()
                .icon(() -> new ItemStack(ModBlocks.CYAN_PORTAL_FRAME))
                .title(Component.translatable("itemGroup.cyan-world"))
                .build();

        public static final Item CYAN_ORE_SHARD = Registry.register(
                BuiltInRegistries.ITEM, CyanWorld.id("cyan_ore_shard"),
                new Item(new Item.Properties()));

        public static final Item YAHU_PICKAXE = Registry.register(
        BuiltInRegistries.ITEM, CyanWorld.id("yahu_pickaxe"),
        new PickaxeItem(YahuTier.INSTANCE, new Item.Properties()
                .attributes(PickaxeItem.createAttributes(YahuTier.INSTANCE, 1.0F, -2.8F))));
        
        public static final Item YAHU_AXE = Registry.register(
        BuiltInRegistries.ITEM, CyanWorld.id("yahu_axe"),  
        new AxeItem(YahuTier.INSTANCE, new Item.Properties()
                .attributes(AxeItem.createAttributes(YahuTier.INSTANCE, 5.0F, -3.0F))));
        
        public static final Item YAHU_SHOVEL = Registry.register(
        BuiltInRegistries.ITEM, CyanWorld.id("yahu_shovel"),
        new ShovelItem(YahuTier.INSTANCE, new Item.Properties()
                .attributes(ShovelItem.createAttributes(YahuTier.INSTANCE, 1.5F, -3.0F))));
        
        public static final Item YAHU_HOE = Registry.register(
        BuiltInRegistries.ITEM, CyanWorld.id("yahu_hoe"),
        new HoeItem(YahuTier.INSTANCE, new Item.Properties()
                .attributes(HoeItem.createAttributes(YahuTier.INSTANCE, -4.0F, 0.0F))));

        public static final Item YAHU_SWORD = Registry.register(
        BuiltInRegistries.ITEM, CyanWorld.id("yahu_sword"),
        new SwordItem(YahuTier.INSTANCE, new Item.Properties()
                .attributes(SwordItem.createAttributes(YahuTier.INSTANCE, 3, -2.4F))));
                
        public static final Item TOTEM_OF_YAHU = Registry.register(
        BuiltInRegistries.ITEM, CyanWorld.id("totem_of_yahu"),
        new Item(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

        public static void initialize() {
                Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_KEY, TAB);
                ItemGroupEvents.modifyEntriesEvent(TAB_KEY)
                .register(entries -> { 
                        entries.accept(ModBlocks.CYAN_PORTAL_FRAME);
                        entries.accept(ModBlocks.CYAN_STONE);
                        entries.accept(ModBlocks.CYAN_ORE);
                        entries.accept(CYAN_ORE_SHARD);
                        entries.accept(YAHU_PICKAXE);
                        entries.accept(YAHU_AXE);
                        entries.accept(YAHU_SHOVEL);
                        entries.accept(YAHU_HOE);
                        entries.accept(YAHU_SWORD);
                        entries.accept(TOTEM_OF_YAHU);
                });
        }
}