package net.sleepingJS.sleepingmod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sleepingJS.sleepingmod.SleepingMod;
import net.sleepingJS.sleepingmod.item.custom.MetalDetectorItem;
import net.sleepingJS.sleepingmod.item.custom.SpeedKingItem;

public class ModItems {
    // Modded items class gets forge to register items that are listed under SleepingMod.MOD_ID
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SleepingMod.MOD_ID);

    // Basic initialization of a new empty item
    // Give it a name, and then do a lambda to create a new item with new properties, im assuming empty?
    public static final RegistryObject<Item> GYRO = ITEMS.register("gyro",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SKINNY_GYRO = ITEMS.register("skinny_gyro",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DIEGO = ITEMS.register("diego",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> METAL_DETECTOR = ITEMS.register("metal_detector",
            () -> new MetalDetectorItem(new Item.Properties().durability(100)));
    public static final RegistryObject<Item> JOBIN = ITEMS.register("jobin",
            () -> new SpeedKingItem(new Item.Properties()));
    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
