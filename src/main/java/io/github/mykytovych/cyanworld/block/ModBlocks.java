package io.github.mykytovych.cyanworld.block;

import java.util.function.Function;

import io.github.mykytovych.cyanworld.CyanWorld;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.SoundType;	
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.DropExperienceBlock;	

public class ModBlocks {
	public static final Block CYAN_PORTAL_FRAME = register(
			new Block(BlockBehaviour.Properties.of().sound(SoundType.NETHER_GOLD_ORE).strength(5f, 12.0f).requiresCorrectToolForDrops()),
			"cyan_portal_frame",
			true
	);
	
	public static final Block CYAN_STONE = register(
			new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(1.5f, 6.0f).requiresCorrectToolForDrops()),
			"cyan_stone",
			true
	);

	public static final Block CYAN_ORE = register(
			new DropExperienceBlock(UniformInt.of(3, 8),
					BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3.0f, 6.0f).requiresCorrectToolForDrops()),
			"cyan_ore",
			true
	);

	public static void initialize() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
				.register(entries -> {
					entries.accept(CYAN_PORTAL_FRAME);
					entries.accept(CYAN_STONE);
					entries.accept(CYAN_ORE);
				});
	}

	public static Block register(Block block, String name, boolean shouldRegisterItem) {
		ResourceLocation id = CyanWorld.id(name);
		if (shouldRegisterItem) {
			BlockItem blockItem = new BlockItem(block, new Item.Properties());
			Registry.register(BuiltInRegistries.ITEM, id, blockItem);
		}

		return Registry.register(BuiltInRegistries.BLOCK, id, block);
	}
}