package net.sashakyotoz.unusualend.common.entity.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import net.sashakyotoz.unusualend.common.entity.ModEntities;

public class EndstoneTrapperEntity extends Entity {
    private int ticksLeft = 60;

    public EndstoneTrapperEntity(EntityType<? extends EndstoneTrapperEntity> entityType, World world) {
        super(entityType, world);
    }

    public EndstoneTrapperEntity(World world, double x, double y, double z, float yaw, int warmup, LivingEntity owner) {
        this(ModEntities.ENDSTONE_TRAPPER, world);
    }

    @Override
    protected void initDataTracker() {

    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {

    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {

    }

    @Override
    public void tick() {
        super.tick();
        this.ticksLeft--;

        if (ticksLeft > 30) {
            this.teleport(this.getX(), this.getY() + 0.15, this.getZ());
        }

        if (--this.ticksLeft < 0) {
            this.discard();
        }
    }
}
