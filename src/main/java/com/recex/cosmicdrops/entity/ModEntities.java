package com.recex.cosmicdrops.entity;

import com.recex.cosmicdrops.CosmicDrops;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, CosmicDrops.MODID);

    public static final RegistryObject<EntityType<FallingStarEntity>> FALLING_STAR =
            ENTITIES.register("falling_star", () ->
                    EntityType.Builder.<FallingStarEntity>of(FallingStarEntity::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F)
                            .clientTrackingRange(16)
                            .updateInterval(1)
                            .build("falling_star"));

    public static final RegistryObject<EntityType<LightColumnEntity>> LIGHT_COLUMN =
            ENTITIES.register("light_column", () ->
                    EntityType.Builder.<LightColumnEntity>of(LightColumnEntity::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F)
                            .clientTrackingRange(16)
                            .updateInterval(20)
                            .fireImmune()
                            .build("light_column"));

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
