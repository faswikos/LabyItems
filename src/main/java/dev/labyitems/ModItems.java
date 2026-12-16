package dev.labyitems;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item COSMIC_HANDLE = register("cosmic_handle");
    public static final Item COSMIC_PICKAXE = register("cosmic_pickaxe");

    private ModItems() {}

    private static Item register(String name) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(LabyItems.MOD_ID, name)
        );
        Item item = new Item(new Item.Properties().setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        LabyItems.LOGGER.info("Registered LabyItems items.");
    }
}
