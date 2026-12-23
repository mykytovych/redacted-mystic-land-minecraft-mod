package io.github.mykytovych.cyanworld.portal;

import io.github.mykytovych.cyanworld.CyanWorld;
import io.github.mykytovych.cyanworld.block.ModBlocks;
import net.kyrptonaught.customportalapi.api.CustomPortalBuilder;

public class ModPortals {

    public static void initialize(){
        CustomPortalBuilder.beginPortal()
        .frameBlock(ModBlocks.CYAN_PORTAL_FRAME)
        .destDimID(CyanWorld.id("cyan_world"))
        .tintColor(0, 255, 242)
        .registerPortal();
    }
}