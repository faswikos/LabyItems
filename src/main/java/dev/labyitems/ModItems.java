package dev.labyitems;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item COSMIC_HANDLE = register("cosmic_handle");
    public static final Item COSMIC_PICKAXE = register("cosmic_pickaxe");

    private ModItems() {}

    private static Item register(String name) {
        Identifier id = Identifier.of(LabyItems.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Items.register(key, Item::new, new Item.Settings());
    }

    public static void initialize() {
        LabyItems.LOGGER.info("Registered LabyItems items.");
    }
}
