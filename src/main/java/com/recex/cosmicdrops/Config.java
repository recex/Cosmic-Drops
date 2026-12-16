package com.recex.cosmicdrops;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.DoubleValue STAR_CHANCE = BUILDER
            .comment("Chance por checagem de cair uma estrela cadente a noite (0.0 a 1.0)")
            .defineInRange("starChance", 0.2, 0.0, 1.0);

    public static final ForgeConfigSpec.BooleanValue SCREEN_FLASHES = BUILDER
            .comment("Clarões de tela. Coloque false se tiver sensibilidade a luz.")
            .define("screenFlashes", true);

    public static final ForgeConfigSpec.BooleanValue CAMERA_SHAKE = BUILDER
            .comment("Tremor de camera nos poderes do Astrolabio")
            .define("cameraShake", true);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
