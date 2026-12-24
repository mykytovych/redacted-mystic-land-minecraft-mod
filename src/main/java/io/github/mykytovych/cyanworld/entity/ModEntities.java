package io.github.mykytovych.cyanworld.entity;

import io.github.mykytovych.cyanworld.CyanWorld;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<BigYahuEntity> BIG_YAHU = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, CyanWorld.id("big_yahu"),
            EntityType.Builder.of(BigYahuEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 2.7F)      
                    .build("big_yahu"));

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(BIG_YAHU, BigYahuEntity.createAttributes());
    }
}