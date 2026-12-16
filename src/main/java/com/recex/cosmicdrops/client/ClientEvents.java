package com.recex.cosmicdrops.client;

import com.recex.cosmicdrops.CosmicDrops;
import com.recex.cosmicdrops.entity.ModEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CosmicDrops.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FALLING_STAR.get(),
                context -> new ThrownItemRenderer<>(context, 3.0F, true));
        event.registerEntityRenderer(ModEntities.LIGHT_COLUMN.get(), LightColumnRenderer::new);
    }
}
