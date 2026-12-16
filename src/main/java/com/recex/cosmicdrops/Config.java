package com.recex.cosmicdrops;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.DoubleValue STAR_CHANCE = BUILDER
            .comment("Chance (0.0 a 1.0) de cair uma estrela a cada 5 segundos, por jogador, a noite")
            .defineInRange("starChance", 0.2, 0.0, 1.0);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
