package net.sleepingJS.sleepingmod.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sleepingJS.sleepingmod.SleepingMod;

public class ModEffects{
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, SleepingMod.MOD_ID);

    public static final RegistryObject<MobEffect> STACKING =
            MOB_EFFECTS.register("stacking", StackingEffect::new);

    public static void register(IEventBus eventBus)
    {
        MOB_EFFECTS.register(eventBus);
    }

}
