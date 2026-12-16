package com.recex.cosmicdrops.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class CosmicAstrolabeItem extends Item {

    private static final double RANGE = 100.0;

    public CosmicAstrolabeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            HitResult hit = player.pick(RANGE, 1.0F, false);

            if (hit.getType() == HitResult.Type.BLOCK) {
                Vec3 pos = hit.getLocation();
                player.getCooldowns().addCooldown(this, 100);

                for (int i = 0; i < 30; i++) {
                    serverLevel.sendParticles(ParticleTypes.END_ROD,
                            pos.x, pos.y + i, pos.z, 2, 0.1, 0.0, 0.1, 0.0);
                }

                player.displayClientMessage(Component.translatable(
                        "message.cosmicdrops.astrolabe_target",
                        (int) pos.x, (int) pos.y, (int) pos.z), true);
            } else {
                player.displayClientMessage(
                        Component.translatable("message.cosmicdrops.astrolabe_miss"), true);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
