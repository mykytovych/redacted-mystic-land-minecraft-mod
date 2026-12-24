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
import net.minecraft.world.item.Item;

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

        public static void initialize() {
                Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_KEY, TAB);
                ItemGroupEvents.modifyEntriesEvent(TAB_KEY)
                .register(entries -> { 
                        entries.accept(ModBlocks.CYAN_PORTAL_FRAME);
                        entries.accept(ModBlocks.CYAN_STONE);
                        entries.accept(ModBlocks.CYAN_ORE);
                        entries.accept(CYAN_ORE_SHARD);
                });
        }
}