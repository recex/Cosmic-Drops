package com.recex.cosmicdrops.entity;

import com.recex.cosmicdrops.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class FallingStarEntity extends ThrowableItemProjectile {

    public FallingStarEntity(EntityType<? extends FallingStarEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.STAR_FRAGMENT.get();
    }

    @Override
    protected float getGravity() {
        return 0.03F;
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide) {
            for (int i = 0; i < 3; i++) {
                level().addParticle(ParticleTypes.END_ROD,
                        getX() + random.nextGaussian() * 0.1,
                        getY() + random.nextGaussian() * 0.1,
                        getZ() + random.nextGaussian() * 0.1,
                        0, 0, 0);
            }
        } else if (tickCount > 600) {
            discard();
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.FLASH,
                    getX(), getY(), getZ(), 1, 0, 0, 0, 0);
            serverLevel.sendParticles(ParticleTypes.END_ROD,
                    getX(), getY() + 0.5, getZ(), 40, 0.5, 0.5, 0.5, 0.2);
            serverLevel.playSound(null, getX(), getY(), getZ(),
                    SoundEvents.GENERIC_EXPLODE, SoundSource.NEUTRAL, 1.0F, 1.5F);

            int amount = 2 + random.nextInt(4);
            spawnAtLocation(new ItemStack(ModItems.STAR_FRAGMENT.get(), amount));
            discard();
        }
    }
}
