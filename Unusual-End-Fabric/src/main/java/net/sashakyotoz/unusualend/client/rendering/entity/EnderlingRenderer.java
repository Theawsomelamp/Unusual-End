
package net.sashakyotoz.unusualend.client.rendering.entity;


import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.client.rendering.custom.SpiritMaskRenderer;
import net.sashakyotoz.unusualend.client.rendering.entity.model.EnderlingModel;
import net.sashakyotoz.unusualend.common.entity.custom.EnderlingEntity;
import net.sashakyotoz.unusualend.common.items.custom.MaskItem;

public class EnderlingRenderer extends MobEntityRenderer<EnderlingEntity, EnderlingModel<EnderlingEntity>> {
    public EnderlingRenderer(EntityRendererFactory.Context context) {
        super(context, new EnderlingModel<>(context.getPart(EnderlingModel.LAYER_LOCATION)), 0.4f);
        this.addFeature(new MaskRenderer(this));
    }

    @Override
    public Identifier getTexture(EnderlingEntity entity) {
        return UnusualEnd.makeID("textures/entities/undead_enderling.png");
    }

    public static class MaskRenderer extends FeatureRenderer<EnderlingEntity, EnderlingModel<EnderlingEntity>> {
        private static final SpiritMaskRenderer<?> spiritMask = new SpiritMaskRenderer<>(SpiritMaskRenderer.getTexturedModelData().createModel());
        private final EnderlingModel<EnderlingEntity> contextModel;

        public MaskRenderer(FeatureRendererContext<EnderlingEntity, EnderlingModel<EnderlingEntity>> context) {
            super(context);
            this.contextModel = context.getModel();
        }

        @Override
        public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, EnderlingEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
            if (!entity.getEquippedStack(EquipmentSlot.HEAD).isEmpty() && entity.getEquippedStack(EquipmentSlot.HEAD).getItem() instanceof MaskItem mask) {
                matrices.push();
                matrices.translate(0.0f, 0.2f, 0.05f);
                contextModel.getHead().rotate(matrices);
                matrices.scale(1.08F, 1.08F, 1.08F);
                VertexConsumer vertexConsumer = ItemRenderer.getArmorGlintConsumer(vertexConsumers, spiritMask.getLayer(UnusualEnd.makeID("textures/entities/spirit_mask_" + mask.getMaskType() + ".png")), false, entity.getEquippedStack(EquipmentSlot.HEAD).hasGlint());
                spiritMask.render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 1.0F);
                matrices.pop();
            }
        }
    }
}