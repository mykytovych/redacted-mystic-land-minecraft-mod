package io.github.mykytovych.cyanworld.item;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;

public class YahuTotem {
    public static void initialize() {
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, source, amount) -> {
            if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;

            for (InteractionHand hand : InteractionHand.values()) {
                ItemStack stack = entity.getItemInHand(hand);
                if (stack.is(ModItems.TOTEM_OF_YAHU)) {
                    stack.shrink(1);
                    entity.setHealth(1.0F);
                    entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 1)); 
                    entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 6000, 1));    
                    entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 9)); 
                    entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 60, 4));          
                    entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
                    entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
                    entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 800, 0));
                    entity.level().broadcastEntityEvent(entity, (byte) 35); 
                    return false; 
                }
            }
            return true;
        });
    }
}