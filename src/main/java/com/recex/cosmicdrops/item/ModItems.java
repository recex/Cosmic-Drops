package com.recex.cosmicdrops.item;

import com.recex.cosmicdrops.CosmicDrops;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CosmicDrops.MODID);

    public static final RegistryObject<Item> STAR_FRAGMENT = ITEMS.register("star_fragment",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> STAR_SWORD = ITEMS.register("star_sword",
            () -> new SwordItem(ModTiers.STAR, 3, -2.4F, new Item.Properties().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> STAR_PICKAXE = ITEMS.register("star_pickaxe",
            () -> new PickaxeItem(ModTiers.STAR, 1, -2.8F, new Item.Properties().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> COSMIC_ASTROLABE = ITEMS.register("cosmic_astrolabe",
            () -> new CosmicAstrolabeItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
