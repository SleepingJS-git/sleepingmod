package net.sleepingJS.sleepingmod.effects;

import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class StackingEffect extends MobEffect {
    public StackingEffect(){
        super(MobEffectCategory.HARMFUL, 0xCF5334);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {

        if (amplifier == 9){
            entity.hurt(entity.damageSources().magic(), 10);
            entity.removeEffect(this);
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }
}
