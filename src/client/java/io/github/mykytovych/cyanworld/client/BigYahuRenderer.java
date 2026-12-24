package io.github.mykytovych.cyanworld.client;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.mykytovych.cyanworld.CyanWorld;
import io.github.mykytovych.cyanworld.entity.BigYahuEntity;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BigYahuRenderer extends HumanoidMobRenderer<BigYahuEntity, PlayerModel<BigYahuEntity>> {
    private static final ResourceLocation TEXTURE = CyanWorld.id("textures/entity/big_yahu.png");

    public BigYahuRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(BigYahuEntity entity) { return TEXTURE; }

    @Override
    protected void scale(BigYahuEntity entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(1.5F, 1.5F, 1.5F);
    }
}