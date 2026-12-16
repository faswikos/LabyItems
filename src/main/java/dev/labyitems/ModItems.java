package dev.labyitems;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item COSMIC_HANDLE = register("cosmic_handle");
    public static final Item COSMIC_PICKAXE = register("cosmic_pickaxe");

    private ModItems() {}

    private static Item register(String name) {
        RegistryKey<Item> key = RegistryKey.of(
                RegistryKeys.ITEM,
                Identifier.of(LabyItems.MOD_ID, name)
        );
        Item item = new Item(new Item.Settings().registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void initialize() {
        LabyItems.LOGGER.info("Registered LabyItems items.");
    }
}
