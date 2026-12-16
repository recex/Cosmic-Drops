package com.recex.cosmicdrops.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

@Mod.EventBusSubscriber(modid = "cosmicdrops", bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModNetwork {

    private static final String PROTOCOL = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation("cosmicdrops", "main"),
            () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> CHANNEL.messageBuilder(ScreenEffectPacket.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(ScreenEffectPacket::encode)
                .decoder(ScreenEffectPacket::decode)
                .consumerMainThread(ScreenEffectPacket::handle)
                .add());
    }
}
