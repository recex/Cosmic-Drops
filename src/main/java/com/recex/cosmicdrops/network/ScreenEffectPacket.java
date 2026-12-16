package com.recex.cosmicdrops.network;

import com.recex.cosmicdrops.client.ClientEffects;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

public class ScreenEffectPacket {

    public static final int FLASH = 0;
    public static final int SHAKE = 1;
    public static final int ZOOM = 2;

    private final int type;
    private final float intensity;
    private final int duration;

    public ScreenEffectPacket(int type, float intensity, int duration) {
        this.type = type;
        this.intensity = intensity;
        this.duration = duration;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(type);
        buf.writeFloat(intensity);
        buf.writeInt(duration);
    }

    public static ScreenEffectPacket decode(FriendlyByteBuf buf) {
        return new ScreenEffectPacket(buf.readInt(), buf.readFloat(), buf.readInt());
    }

    public static void handle(ScreenEffectPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                        ClientEffects.handle(msg.type, msg.intensity, msg.duration)));
        ctx.get().setPacketHandled(true);
    }
}
