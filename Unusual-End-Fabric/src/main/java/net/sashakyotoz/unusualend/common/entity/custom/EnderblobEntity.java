package net.sashakyotoz.unusualend.common.entity.custom;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BrushItem;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.common.blocks.ModBlocks;
import net.sashakyotoz.unusualend.common.items.ModItems;

public class EnderblobEntity extends EndermiteEntity {
    private int cooldownTicks = 0;

    public EnderblobEntity(EntityType<? extends EndermiteEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.add(2, new ActiveTargetGoal(this, PlayerEntity.class, false, false));
        this.goalSelector.add(3, new RevengeGoal(this));
        this.goalSelector.add(4, new FollowMobGoal(this, 1.0, 10.0f, 5.0f));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(6, new LookAroundGoal(this));
    }

    public static DefaultAttributeContainer.Builder createEnderblobAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 24.0F)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.3F)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.2);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (source.isIn(TagKey.of(RegistryKeys.DAMAGE_TYPE, UnusualEnd.makeID("enderblob_immune")))) return false;

        return super.damage(source, amount);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (player.getStackInHand(Hand.MAIN_HAND).getItem() instanceof BrushItem item && cooldownTicks == 0) {
            World world = this.getWorld();
            if (!player.getAbilities().creativeMode) {
                item.getDefaultStack().damage(1, player, playerEntity -> playerEntity.sendEquipmentBreakStatus(
                        player.getActiveHand() == Hand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND));
            }

            this.dropItem(ModItems.ENDERBLOB_MOULT);
            this.damage(world.getDamageSources().generic(), 0.1f);
            world.playSoundFromEntity(null, this, SoundEvents.ITEM_BRUSH_BRUSHING_GENERIC, SoundCategory.PLAYERS, 1.0F, 1.0F);

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, ModBlocks.ENDERBLOB_BLOCK.getDefaultState()), this.getX(), this.getY() + 0.2, this.getZ(), 15, 0.3, 0.3, 0.3, 0.0);
            }
            cooldownTicks = 120;

            return ActionResult.SUCCESS;
        }

        return super.interactMob(player, hand);
    }

    @Override
    protected void mobTick() {
        super.mobTick();

        if (cooldownTicks > 0) {
            cooldownTicks--;
        }
    }
}
