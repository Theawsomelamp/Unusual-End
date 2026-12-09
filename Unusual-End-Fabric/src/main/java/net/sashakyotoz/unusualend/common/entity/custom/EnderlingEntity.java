package net.sashakyotoz.unusualend.common.entity.custom;

import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sashakyotoz.unusualend.UnusualEnd;
import org.jetbrains.annotations.Nullable;

public class EnderlingEntity extends HostileEntity {

    public EnderlingEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        experiencePoints = 1;
        this.moveControl = new FlightMoveControl(this, 10, true);
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new BirdNavigation(this, world);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.add(2, new ActiveTargetGoal(this, PlayerEntity.class, false, false) {
            @Override
            public boolean canStart() {
                return super.canStart() && !(EnderlingEntity.this.getTarget() != null && EnderlingEntity.this.getTarget().getEquippedStack(EquipmentSlot.HEAD).isIn(TagKey.of(RegistryKeys.ITEM, UnusualEnd.makeID("enderling_mask"))));
            }

            @Override
            public boolean shouldContinue() {
                return super.shouldContinue() && !(EnderlingEntity.this.getTarget() != null && EnderlingEntity.this.getTarget().getEquippedStack(EquipmentSlot.HEAD).isIn(TagKey.of(RegistryKeys.ITEM, UnusualEnd.makeID("enderling_mask"))));
            }
        });
        this.goalSelector.add(3, new RevengeGoal(this));
        this.goalSelector.add(4, new FollowMobGoal(this, 1.0, 10.0f, 5.0f));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 1.0) {
            @Override
            protected Vec3d getWanderTarget() {
                Random random = EnderlingEntity.this.getRandom();
                double dir_x = EnderlingEntity.this.getX() + ((random.nextFloat() * 2 - 1) * 16);
                double dir_y = EnderlingEntity.this.getY() + ((random.nextFloat() * 2 - 1) * 16);
                double dir_z = EnderlingEntity.this.getZ() + ((random.nextFloat() * 2 - 1) * 16);
                return new Vec3d(dir_x, dir_y, dir_z);
            }
        });
        this.goalSelector.add(6, new LookAroundGoal(this));
    }

    public static DefaultAttributeContainer.Builder createEnderlingAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0)
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 30.0F)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.5)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.3);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (source.isIn(TagKey.of(RegistryKeys.DAMAGE_TYPE, UnusualEnd.makeID("enderblob_immune")))) return false;

        return super.damage(source, amount);
    }

    @Override
    public EntityGroup getGroup() {
        return EntityGroup.UNDEAD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_ENDERMAN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ENDERMAN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_ENDERMAN_DEATH;
    }

    @Override
    protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
        if (random.nextFloat() < UnusualEnd.CONFIG.enderlingMaskChance) {
            this.equipStack(EquipmentSlot.HEAD,
                    Registries.ITEM.getEntryList(TagKey.of(RegistryKeys.ITEM, UnusualEnd.makeID("enderling_mask")))
                            .flatMap(items -> items.getRandom(random))
                            .map(itemEntry -> itemEntry.value().getDefaultStack())
                            .orElse(Items.AIR.getDefaultStack()));
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getEntityWorld() instanceof ServerWorld serverWorld && (this.age % 2 == 0)) {
            serverWorld.spawnParticles(ParticleTypes.REVERSE_PORTAL, (this.getX() + 0.1), (this.getY() + 0.3), (this.getZ() + 0.1), 1, 0.3, 0.3, 0.3, 0.01);
        }
    }

    @Override
    protected float getDropChance(EquipmentSlot slot) {
        float f = super.getDropChance(slot);
        if (slot == EquipmentSlot.HEAD) {
            f = 0.6f;
        }
        return f;
    }

    protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
    }

    @Override
    public @Nullable EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData, @Nullable NbtCompound entityNbt) {
        initEquipment(world.getRandom(), difficulty);

        return super.initialize(world, difficulty, spawnReason, entityData, entityNbt);
    }
}
