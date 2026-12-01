package net.sleepingJS.sleepingmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sleepingJS.sleepingmod.SleepingMod;
import net.sleepingJS.sleepingmod.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SleepingMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SLEEPING_TAB = CREATIVE_MODE_TABS.register("sleeping_tab",
            () -> CreativeModeTab.builder().icon(                             // Sets up a new tab in creative. Then it sets the icon to the gyro item
                () -> new ItemStack(ModItems.GYRO.get()))
            .title(Component.translatable("creativetab.sleeping_tab"))  // Then it sets the title of the tab
            .displayItems((pParameters, pOutput) -> {   // Then it adds all the modded items and vanilla items into this tab
                pOutput.accept((ModItems.GYRO.get()));
                pOutput.accept((ModItems.SKINNY_GYRO.get()));
                pOutput.accept((ModItems.DIEGO.get()));
                pOutput.accept((ModBlocks.DIEGO_BLOCK.get()));
                pOutput.accept((ModItems.METAL_DETECTOR.get()));
                pOutput.accept((ModItems.JOBIN.get()));
                pOutput.accept(Items.DIAMOND);

            })
            .build()                                                          // Then builds
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
