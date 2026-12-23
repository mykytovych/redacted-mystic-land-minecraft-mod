package io.github.mykytovych.cyanworld.sound;

import io.github.mykytovych.cyanworld.CyanWorld;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent CYAN_MUSIC = Registry.register(
            BuiltInRegistries.SOUND_EVENT,
            CyanWorld.id("music.cyan_world"),
            SoundEvent.createVariableRangeEvent(CyanWorld.id("music.cyan_world")));

    public static void initialize() {}
}