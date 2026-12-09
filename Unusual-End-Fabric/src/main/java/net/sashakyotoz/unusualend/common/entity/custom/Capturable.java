package net.sashakyotoz.unusualend.common.entity.custom;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import java.util.Optional;

public interface Capturable extends Bucketable {

    static <T extends LivingEntity & Capturable> Optional<ActionResult> tryCapture(PlayerEntity player, Hand hand, T entity, Item captureItem) {
        ItemStack itemStack = player.getStackInHand(hand);
        if (itemStack.getItem() == captureItem && entity.isAlive()) {
            entity.playSound(entity.getBucketFillSound(), 1.0F, 1.0F);
            ItemStack itemStack2 = entity.getBucketItem();
            entity.copyDataToStack(itemStack2);
            ItemStack itemStack3 = ItemUsage.exchangeStack(itemStack, player, itemStack2, false);
            player.setStackInHand(hand, itemStack3);
            World world = entity.getWorld();
            if (!world.isClient) {
                Criteria.FILLED_BUCKET.trigger((ServerPlayerEntity)player, itemStack2);
            }

            entity.discard();
            return Optional.of(ActionResult.success(world.isClient));
        } else {
            return Optional.empty();
        }
    }
}
