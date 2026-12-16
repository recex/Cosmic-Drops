package com.recex.cosmicdrops.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModTiers {
    public static final ForgeTier STAR = new ForgeTier(
            3,      // nivel de mineracao (igual diamante)
            1200,   // durabilidade
            8.0F,   // velocidade de mineracao
            2.0F,   // bonus de dano
            20,     // encantabilidade
            BlockTags.NEEDS_DIAMOND_TOOL,
            () -> Ingredient.of(ModItems.STAR_FRAGMENT.get()));
}
