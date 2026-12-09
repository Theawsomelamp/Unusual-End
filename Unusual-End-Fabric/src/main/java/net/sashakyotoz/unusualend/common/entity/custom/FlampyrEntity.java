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
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.ServerConfigHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.common.entity.ModEntities;
import net.sashakyotoz.unusualend.common.items.ModItems;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.UUID;

public class FlampyrEntity extends TameableEntity implements Capturable {
    public FlampyrEntity(EntityType<? extends TameableEntity> entityType, World world) {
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
        this.goalSelector.add(0, new EscapeDangerGoal(this, 1.25));
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 4.0f));
        this.goalSelector.add(3, new FlampyrEntity.StayGoal(this));
        this.goalSelector.add(4, new AnimalMateGoal(this, 1.2));
        this.goalSelector.add(5, new TemptGoal(this, 1.2, Ingredient.ofItems(ModItems.END_BLOB), false));
        this.goalSelector.add(6, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.add(7, new FollowOwnerGoal(this, 1.2, 8.0f, 4.0f, false));
        this.goalSelector.add(8, new WanderAroundFarGoal(this, 1.0) {
            @Override
            protected Vec3d getWanderTarget() {
                Random random = FlampyrEntity.this.getRandom();
                double dir_x = FlampyrEntity.this.getX() + ((random.nextFloat() * 2 - 1) * 16);
                double dir_y = FlampyrEntity.this.getY() + ((random.nextFloat() * 2 - 1) * 16);
                double dir_z = FlampyrEntity.this.getZ() + ((random.nextFloat() * 2 - 1) * 16);
                return new Vec3d(dir_x, dir_y, dir_z);
            }
        });
        this.goalSelector.add(9, new LookAroundGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal(this, EnderblobEntity.class, false, false));
        this.targetSelector.add(2, new ActiveTargetGoal(this, EndermiteEntity.class, false, false));
        // Todo: Add small EnderBulb targeting once entity exists
    }

    public static DefaultAttributeContainer.Builder createFlampyrAttributes() {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.2)
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0F)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.2)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.4);
    }

    @Override
    public EntityGroup getGroup() {
        return EntityGroup.ARTHROPOD;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (source.isIn(TagKey.of(RegistryKeys.DAMAGE_TYPE, UnusualEnd.makeID("enderblob_immune")))) return false;

        return super.damage(source, amount);
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack itemStack = player.getStackInHand(hand);
        Item item = itemStack.getItem();
        if (this.getWorld().isClient) {
            boolean bl = this.isOwner(player) || this.isTamed() || itemStack.isOf(ModItems.END_BLOB) && !this.isTamed();
            return bl ? ActionResult.CONSUME : ActionResult.PASS;
        } else {
            if (this.isTamed()) {
                if (this.isBreedingItem(itemStack) && this.getHealth() < this.getMaxHealth()) {
                    if (!player.getAbilities().creativeMode) {
                        itemStack.decrement(1);
                    }

                    this.heal(item.getFoodComponent().getHunger());
                    return ActionResult.SUCCESS;
                }

                this.setSitting(!this.isSitting());
                player.sendMessage(this.getName().copy().append(Text.translatable(this.isSitting() ? "text.unusualend.sit" : "text.unusualend.follow")), true);
            } else if (itemStack.isOf(ModItems.END_BLOB)) {
                if (!player.getAbilities().creativeMode) {
                    itemStack.decrement(1);
                }

                if (this.random.nextInt(3) == 0) {
                    this.setOwner(player);
                    this.navigation.stop();
                    this.setTarget(null);
                    this.setSitting(true);
                    this.getWorld().sendEntityStatus(this, EntityStatuses.ADD_POSITIVE_PLAYER_REACTION_PARTICLES);
                } else {
                    this.getWorld().sendEntityStatus(this, EntityStatuses.ADD_NEGATIVE_PLAYER_REACTION_PARTICLES);
                }

                return ActionResult.SUCCESS;
            }

            Capturable.tryCapture(player, hand, this, Items.BUCKET);
            return super.interactMob(player, hand);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (Math.random() < 0.05) {
            this.getEntityWorld().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
        }
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack == ModItems.END_BLOB.getDefaultStack();
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_PARROT_FLY;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ENDERMITE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_ENDERMITE_DEATH;
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return ModEntities.ENDER_FIREFLY.create(world);
    }

    @Override
    public EntityView method_48926() {
        return this.getEntityWorld();
    }

    @Override
    public @Nullable LivingEntity getOwner() {
        return super.getOwner();
    }

    protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
    }

    @Override
    public boolean isFromBucket() {
        return false;
    }

    @Override
    public void setFromBucket(boolean fromBucket) {

    }

    @Override
    public void copyDataToStack(ItemStack stack) {
        Bucketable.copyDataToStack(this, stack);
        NbtCompound nbtCompound = stack.getOrCreateNbt();
        nbtCompound.putInt("Age", this.getBreedingAge());

        if (this.getOwnerUuid() != null) {
            nbtCompound.putUuid("Owner", this.getOwnerUuid());
        }
    }

    @Override
    public void copyDataFromNbt(NbtCompound nbt) {
        Bucketable.copyDataFromNbt(this, nbt);
        if (nbt.contains("Age")) {
            this.setBreedingAge(nbt.getInt("Age"));
        }

        UUID uUID;
        if (nbt.containsUuid("Owner")) {
            uUID = nbt.getUuid("Owner");
        } else {
            String string = nbt.getString("Owner");
            uUID = ServerConfigHandler.getPlayerUuidByName(this.getServer(), string);
        }

        if (uUID != null) {
            try {
                this.setOwnerUuid(uUID);
                this.setTamed(true);
            } catch (Throwable t) {
                this.setTamed(false);
            }
        }
    }

    @Override
    public ItemStack getBucketItem() {
        return ModItems.ENDER_FIREFLY_BUCKET.getDefaultStack();
    }

    @Override
    public SoundEvent getBucketFillSound() {
        return SoundEvents.ENTITY_ENDERMITE_HURT;
    }

    public static class StayGoal extends Goal {
        private final TameableEntity tameable;

        public StayGoal(TameableEntity tameable) {
            this.tameable = tameable;
            this.setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
        }

        @Override
        public boolean shouldContinue() {
            return this.tameable.isSitting();
        }

        @Override
        public boolean canStart() {
            if (!this.tameable.isTamed()) {
                return false;
            } else if (this.tameable.isInsideWaterOrBubbleColumn()) {
                return false;
            } else {
                LivingEntity livingEntity = this.tameable.getOwner();
                if (livingEntity == null) {
                    return true;
                } else {
                    return (this.tameable.getTarget() == null || !this.tameable.getTarget().isAlive()) && this.tameable.isSitting();
                }
            }
        }

        @Override
        public void start() {
            this.tameable.getNavigation().stop();
            this.tameable.setInSittingPose(true);
        }

        @Override
        public void stop() {
            this.tameable.setInSittingPose(false);
        }
    }

}
