package io.github.mykytovych.cyanworld.client;

import io.github.mykytovych.cyanworld.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.resources.ResourceLocation;
import io.github.mykytovych.cyanworld.CyanWorld;
import io.github.mykytovych.cyanworld.entity.ModEntities;

public class CyanWorldClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.BIG_YAHU, BigYahuRenderer::new);
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
	}
}