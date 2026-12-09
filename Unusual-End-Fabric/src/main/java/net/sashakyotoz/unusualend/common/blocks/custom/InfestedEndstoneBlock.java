package net.sashakyotoz.unusualend.common.blocks.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.DustColorTransitionParticleEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.sashakyotoz.unusualend.common.entity.ModEntities;
import net.sashakyotoz.unusualend.common.entity.custom.EndstoneTrapperEntity;
import org.joml.Vector3f;

public class InfestedEndstoneBlock extends Block {
    public InfestedEndstoneBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            if (!livingEntity.isSneaking() && !livingEntity.hasStatusEffect(StatusEffects.INVISIBILITY)) {
                livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 3, 4, false, false));
                if (!world.getDifficulty().equals(Difficulty.PEACEFUL)) {
                    if (!world.getEntitiesByClass(EndstoneTrapperEntity.class, Box.of(pos.toCenterPos(), 8, 8, 8), (trapperEntity) -> true).isEmpty()) return;
                    if (world instanceof ServerWorld serverWorld) {
                        Entity trapperEntity = ModEntities.ENDSTONE_TRAPPER.spawn(serverWorld, pos, SpawnReason.TRIGGERED);
                        if (trapperEntity != null) {
                            trapperEntity.setYaw(world.getRandom().nextFloat() * 360.0F);
                            trapperEntity.setVelocity(0.0, 0.5, 0.0);
                            serverWorld.spawnParticles(new DustColorTransitionParticleEffect(new Vector3f(0.976f, 1.0f, 0.62f), new Vector3f(0.706f, 0.451f, 0.725f), 1.5f), pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 20, 0.3, 0.3, 0.3, 0);
                            livingEntity.damage(new DamageSource(RegistryEntry.of(new DamageType("trapper_damages", 0.15f))), 2.0f);
                        }
                        world.playSound(null, pos, SoundEvents.ENTITY_EVOKER_FANGS_ATTACK, SoundCategory.NEUTRAL);
                    }
                }
            }
        }

        super.onSteppedOn(world, pos, state, entity);
    }
}
