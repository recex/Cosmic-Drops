package com.recex.cosmicdrops.event;

import com.recex.cosmicdrops.CosmicDrops;
import com.recex.cosmicdrops.Config;
import com.recex.cosmicdrops.entity.FallingStarEntity;
import com.recex.cosmicdrops.entity.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CosmicDrops.MODID)
public class StarSpawner {

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.level instanceof ServerLevel level)) return;
        if (level.dimension() != Level.OVERWORLD) return;

        long time = level.getDayTime() % 24000;
        if (time < 13000 || time > 23000) return;
        if (level.getGameTime() % 100 != 0) return;

        for (ServerPlayer player : level.players()) {
            if (level.random.nextFloat() > Config.STAR_CHANCE.get()) continue;

            double x = player.getX() + (level.random.nextDouble() - 0.5) * 96;
            double z = player.getZ() + (level.random.nextDouble() - 0.5) * 96;
            double y = Math.min(player.getY() + 100, level.getMaxBuildHeight() - 5);

            FallingStarEntity star = new FallingStarEntity(ModEntities.FALLING_STAR.get(), level);
            star.setPos(x, y, z);
            star.setDeltaMovement(
                    (level.random.nextDouble() - 0.5) * 0.8,
                    -0.6,
                    (level.random.nextDouble() - 0.5) * 0.8);
            level.addFreshEntity(star);
            player.displayClientMessage(Component.translatable("message.cosmicdrops.star_fall"), true);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.AMBIENT, 1.0F, 1.5F);
        }
    }
}
