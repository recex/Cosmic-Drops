package com.recex.cosmicdrops.client;

import com.recex.cosmicdrops.network.ScreenEffectPacket;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "cosmicdrops", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ClientEffects {

    private static int flashTicks = 0;
    private static int flashMax = 1;
    private static float flashIntensity = 0.0F;

    public static void handle(int type, float intensity, int duration) {
        if (type == ScreenEffectPacket.FLASH) {
            flashIntensity = intensity;
            flashMax = Math.max(1, duration);
            flashTicks = flashMax;
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && flashTicks > 0) {
            flashTicks--;
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        if (flashTicks <= 0) {
            return;
        }
        float progress = Mth.clamp((flashTicks - event.getPartialTick()) / flashMax, 0.0F, 1.0F);
        int alpha = (int) (255.0F * flashIntensity * progress);
        if (alpha <= 0) {
            return;
        }
        int color = (alpha << 24) | 0xFFFFFF;
        int w = event.getWindow().getGuiScaledWidth();
        int h = event.getWindow().getGuiScaledHeight();
        event.getGuiGraphics().fill(0, 0, w, h, color);
    }
}
