package net.sashakyotoz.unusualend.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.mob.MobEntity;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.common.effects.ModEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEntity.class)
public class MobEntityMixin {

    @Inject(method = "tryAttack", at = @At("TAIL"))
    public void addEnderInfectionChance(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (!target.getEntityWorld().isClient) {
            MobEntity entity = (MobEntity) (Object) this;
            if (target instanceof LivingEntity livingEntity) {
                if (entity instanceof EndermiteEntity && Math.random() < UnusualEnd.CONFIG.endermiteInfectChance) {
                    livingEntity.addStatusEffect(new StatusEffectInstance(ModEffects.ENDER_INFECTION, 600), entity);
                } else if (entity instanceof EndermanEntity && Math.random() < UnusualEnd.CONFIG.endermanInfectChance) {
                    livingEntity.addStatusEffect(new StatusEffectInstance(ModEffects.ENDER_INFECTION, 3600), entity);
                }
            }
        }
    }
}
