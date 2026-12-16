package dev.labyitems;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item COSMIC_HANDLE = register("cosmic_handle");
    public static final Item COSMIC_PICKAXE = registerPickaxe("cosmic_pickaxe");

    private ModItems() {}

    private static RegistryKey<Item> itemKey(String name) {
        return RegistryKey.of(
                RegistryKeys.ITEM,
                Identifier.of(LabyItems.MOD_ID, name)
        );
    }

    private static Item register(String name) {
        RegistryKey<Item> key = itemKey(name);
        Item item = new Item(new Item.Settings().registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }

    private static Item registerPickaxe(String name) {
        RegistryKey<Item> key = itemKey(name);
        Item.Settings settings = new Item.Settings()
                .pickaxe(ToolMaterials.DIAMOND, 1.0F, -2.8F)
                .registryKey(key);
        Item item = new Item(settings);
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> entries.add(COSMIC_HANDLE));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register(entries -> entries.add(COSMIC_PICKAXE));

        LabyItems.LOGGER.info("Registered cosmic handle and cosmic pickaxe.");
    }
}
