package io.github.mykytovych.cyanworld.sound;

import io.github.mykytovych.cyanworld.CyanWorld;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

public class ModSounds {
    public static final SoundEvent CYAN_MUSIC = Registry.register(
            BuiltInRegistries.SOUND_EVENT,
            CyanWorld.id("music.cyan_world"),
            SoundEvent.createVariableRangeEvent(CyanWorld.id("music.cyan_world")));


    public static final SoundEvent BIG_YAHU_AMBIENT = register("entity.big_yahu.ambient");
    public static final SoundEvent BIG_YAHU_HURT = register("entity.big_yahu.hurt");
    public static final SoundEvent BIG_YAHU_DEATH = register("entity.big_yahu.death");

    private static SoundEvent register(String name) {
        ResourceLocation id = CyanWorld.id(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void initialize() {}
}