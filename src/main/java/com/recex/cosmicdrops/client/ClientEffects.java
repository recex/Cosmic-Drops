package com.recex.cosmicdrops.client;

import com.recex.cosmicdrops.Config;
import com.recex.cosmicdrops.network.ScreenEffectPacket;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "cosmicdrops", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ClientEffects {

    private static int flashTicks = 0;
    private static int flashMax = 1;
    private static float flashIntensity = 0.0F;

    private static int shakeTicks = 0;
    private static int shakeMax = 1;
    private static float shakeIntensity = 0.0F;

    private static int zoomTicks = 0;
    private static int zoomMax = 1;
    private static float zoomAmount = 0.0F;

    public static void handle(int type, float intensity, int duration) {
        int dur = Math.max(1, duration);
        if (type == ScreenEffectPacket.FLASH) {
            if (!Config.SCREEN_FLASHES.get()) {
                return;
            }
            flashIntensity = intensity;
            flashMax = dur;
            flashTicks = dur;
        } else if (type == ScreenEffectPacket.SHAKE) {
            if (!Config.CAMERA_SHAKE.get()) {
                return;
            }
            shakeIntensity = intensity;
            shakeMax = dur;
            shakeTicks = dur;
        } else if (type == ScreenEffectPacket.ZOOM) {
            zoomAmount = intensity;
            zoomMax = dur;
            zoomTicks = dur;
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (flashTicks > 0) {
            flashTicks--;
        }
        if (shakeTicks > 0) {
            shakeTicks--;
        }
        if (zoomTicks > 0) {
            zoomTicks--;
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

    @SubscribeEvent
    public static void onCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        if (shakeTicks <= 0) {
            return;
        }
        float progress = Mth.clamp((shakeTicks - (float) event.getPartialTick()) / shakeMax, 0.0F, 1.0F);
        float power = shakeIntensity * progress;
        event.setYaw(event.getYaw() + (float) ((Math.random() - 0.5) * 2.0 * power));
        event.setPitch(event.getPitch() + (float) ((Math.random() - 0.5) * 2.0 * power));
        event.setRoll(event.getRoll() + (float) ((Math.random() - 0.5) * 2.0 * power));
    }

    @SubscribeEvent
    public static void onComputeFov(ViewportEvent.ComputeFov event) {
        if (zoomTicks <= 0) {
            return;
        }
        float progress = Mth.clamp((zoomTicks - (float) event.getPartialTick()) / zoomMax, 0.0F, 1.0F);
        event.setFOV(event.getFOV() * (1.0 - zoomAmount * progress));
    }
}
