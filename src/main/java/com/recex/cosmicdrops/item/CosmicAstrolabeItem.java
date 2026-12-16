package com.recex.cosmicdrops.item;

import com.recex.cosmicdrops.entity.FallingStarEntity;
import com.recex.cosmicdrops.entity.ModEntities;
import net.minecraft.core.BlockPos;
import com.recex.cosmicdrops.network.ModNetwork;
import com.recex.cosmicdrops.network.ScreenEffectPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.PacketDistributor;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class CosmicAstrolabeItem extends Item {

    private static final double RANGE = 100.0;
    private static final int COOLDOWN_TICKS = 200;
    private static final int COMET_COUNT = 10;
    private static final double RADIUS = 8.0;

    public CosmicAstrolabeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        HitResult hit = player.pick(RANGE, 1.0F, false);

        if (hit.getType() != HitResult.Type.BLOCK) {
            if (!level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.cosmicdrops.astrolabe_miss"), true);
            }
            return InteractionResultHolder.fail(stack);
        }

        if (!level.isClientSide && level instanceof ServerLevel serverLevel) {
            BlockPos pos = ((BlockHitResult) hit).getBlockPos();
            player.getCooldowns().addCooldown(this, COOLDOWN_TICKS);
            if (player instanceof ServerPlayer sp) { ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> sp), new ScreenEffectPacket(ScreenEffectPacket.FLASH, 0.8F, 30)); }
            if (player instanceof ServerPlayer sp2) { ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> sp2), new ScreenEffectPacket(ScreenEffectPacket.SHAKE, 2.0F, 40)); }
            if (player instanceof ServerPlayer sp3) { ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> sp3), new ScreenEffectPacket(ScreenEffectPacket.ZOOM, 0.25F, 30)); }

            for (int i = 0; i < 30; i++) {
                serverLevel.sendParticles(ParticleTypes.END_ROD,
                        pos.getX() + 0.5, pos.getY() + 1 + i * 2.0, pos.getZ() + 0.5,
                        1, 0.0, 0.0, 0.0, 0.0);
            }

            summonCometRain(serverLevel, Vec3.atCenterOf(pos));

            player.displayClientMessage(Component.translatable("message.cosmicdrops.astrolabe_target",
                    pos.getX(), pos.getY(), pos.getZ()), true);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private void summonCometRain(ServerLevel level, Vec3 target) {
        for (int i = 0; i < COMET_COUNT; i++) {
            FallingStarEntity comet = ModEntities.FALLING_STAR.get().create(level);
            if (comet == null) {
                continue;
            }
            double x = target.x + (level.random.nextDouble() * 2 - 1) * RADIUS;
            double z = target.z + (level.random.nextDouble() * 2 - 1) * RADIUS;
            double y = target.y + 60 + level.random.nextInt(40);
            y = Math.min(y, level.getMaxBuildHeight() - 5);
            comet.setPos(x, y, z);
            comet.setDeltaMovement(
                    (level.random.nextDouble() - 0.5) * 0.1,
                    -0.8,
                    (level.random.nextDouble() - 0.5) * 0.1);
            level.addFreshEntity(comet);
        }
    }
}
