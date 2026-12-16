package com.recex.cosmicdrops;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CosmicDrops.MODID)
public class CosmicDrops {
    public static final String MODID = "cosmicdrops";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CosmicDrops() {
        LOGGER.info("Cosmic Drops carregado!");
    }
}
