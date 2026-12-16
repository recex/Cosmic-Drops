package com.recex.cosmicdrops.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.recex.cosmicdrops.entity.LightColumnEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class LightColumnRenderer extends EntityRenderer<LightColumnEntity> {

    public LightColumnRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(LightColumnEntity entity, float yaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int light) {
        float age = entity.tickCount + partialTick;
        float grow = Mth.clamp(age / 8.0F, 0.0F, 1.0F);
        float fade = Mth.clamp((LightColumnEntity.LIFETIME - age) / 15.0F, 0.0F, 1.0F);
        float scale = grow * fade;
        if (scale <= 0.0F) {
            return;
        }
        long time = entity.level().getGameTime();
        BeaconRenderer.renderBeaconBeam(poseStack, buffer, BeaconRenderer.BEAM_LOCATION, partialTick, 1.0F,
                time, 0, 256, new float[] {0.4F, 1.0F, 0.8F}, 0.3F * scale, 0.5F * scale);
    }

    @Override
    public ResourceLocation getTextureLocation(LightColumnEntity entity) {
        return BeaconRenderer.BEAM_LOCATION;
    }

    @Override
    public boolean shouldRender(LightColumnEntity entity, Frustum frustum, double x, double y, double z) {
        return true;
    }
}
