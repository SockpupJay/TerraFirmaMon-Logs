package com.sockpupjay.terrafirmamon_logs.item;

import com.sockpupjay.terrafirmamon_logs.Terrafirmamon_Logs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Terrafirmamon_Logs.MOD_ID);

    public static final DeferredItem<Item> APRICORNLOG = ITEMS.register("apricornlog",
            () -> new ModdedLogPlacerItem(
                    ResourceLocation.fromNamespaceAndPath("cobblemon", "apricorn_log"),
                    new Item.Properties()
            ));

    public static final DeferredItem<Item> SACCHARINELOG = ITEMS.register("saccharinelog",
            () -> new ModdedLogPlacerItem(
                    ResourceLocation.fromNamespaceAndPath("cobblemon", "saccharine_log"),
                    new Item.Properties()
            ));
    public static final DeferredItem<Item> STRIPPEDSACCHARINELOG = ITEMS.register("stripped_saccharinelog",
            () -> new ModdedLogPlacerItem(
                    ResourceLocation.fromNamespaceAndPath("cobblemon", "stripped_saccharine_log"),
                    new Item.Properties()
            ));
    public static final DeferredItem<Item> STRIPPEDAPRICORNLOG = ITEMS.register("stripped_apricornlog",
            () -> new ModdedLogPlacerItem(
                    ResourceLocation.fromNamespaceAndPath("cobblemon", "stripped_apricorn_log"),
                    new Item.Properties()
            ));
    public static final DeferredItem<Item> APRICORNLUMBER = ITEMS.register("apricornlumber",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SACCHARINELUMBER = ITEMS.register("saccharinelumber",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
