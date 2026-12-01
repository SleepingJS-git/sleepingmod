package net.sleepingJS.sleepingmod.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.sleepingJS.sleepingmod.effects.ModEffects;

public class SpeedKingItem extends Item {
    public SpeedKingItem(Properties properties){
        super(properties);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack pStack, Player pPlayer, LivingEntity pTarget, InteractionHand pUsedHand) {

        if (pUsedHand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        MobEffectInstance effect = pTarget.getEffect(ModEffects.STACKING.get());

        int amplifier = 0;

        if (effect != null) {
            amplifier = effect.getAmplifier();
        }
        pTarget.addEffect(new MobEffectInstance(
                ModEffects.STACKING.get(),
                200,
                amplifier + 1
        ));

        pPlayer.sendSystemMessage(Component.literal(
                "You clicked on: " + pTarget.getName().getString() +
                        " and applied heat level [" + (amplifier + 1) + "]"
        ));

        return InteractionResult.SUCCESS;
    }
}


