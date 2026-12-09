package net.sashakyotoz.unusualend.common.items.custom;

import net.minecraft.block.*;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.item.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

public class CapturedEntityItem extends Item {
    private final EntityType<?> entityType;
    private final SoundEvent emptyingSound;
    private final Item emptyStack;

    public CapturedEntityItem(EntityType<?> type, @Nullable SoundEvent emptyingSound, Item emptyStack, Settings settings) {
        super(settings);
        this.entityType = type;
        this.emptyingSound = emptyingSound;
        this.emptyStack = emptyStack;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        super.useOnBlock(context);
        World world = context.getWorld();
        if (!(world instanceof ServerWorld)) {
            return ActionResult.SUCCESS;
        } else {
            ItemStack itemStack = context.getStack();
            BlockPos blockPos = context.getBlockPos();
            Direction direction = context.getSide();
            BlockState blockState = world.getBlockState(blockPos);

            BlockPos blockPos2;
            if (blockState.getCollisionShape(world, blockPos).isEmpty()) {
                blockPos2 = blockPos;
            } else {
                blockPos2 = blockPos.offset(direction);
            }

            if (this.entityType.spawnFromItemStack((ServerWorld) world, itemStack, null, blockPos2, SpawnReason.BUCKET, true, false) instanceof Bucketable bucketable) {
                bucketable.copyDataFromNbt(itemStack.getOrCreateNbt());
                bucketable.setFromBucket(true);
                world.emitGameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, blockPos);
            }

            if (context.getPlayer() != null && !context.getPlayer().isCreative()) {
                Hand hand = context.getHand();
                ItemStack returnStack = ItemUsage.exchangeStack(itemStack, context.getPlayer(), new ItemStack(emptyStack));
                context.getPlayer().setStackInHand(hand, returnStack);
            }

            if (this.emptyingSound != null) {
                world.playSound(context.getPlayer(), blockPos2, this.emptyingSound, SoundCategory.NEUTRAL, 1.0F, 1.0F);
            }

            return ActionResult.CONSUME;
        }
    }
}
