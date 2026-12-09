package net.sashakyotoz.unusualend.common.util;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class AdvancementHelper {

    public static void grantAdvancement(Entity entity, Identifier id) {
        if (entity instanceof ServerPlayerEntity serverPlayer) {
            Advancement advancement = serverPlayer.server.getAdvancementLoader().get(id);
            AdvancementProgress progress = serverPlayer.getAdvancementTracker().getProgress(advancement);
            if (!progress.isDone()) {
                for (String criteria : progress.getUnobtainedCriteria())
                    serverPlayer.getAdvancementTracker().grantCriterion(advancement, criteria);
            }
        }
    }
}
