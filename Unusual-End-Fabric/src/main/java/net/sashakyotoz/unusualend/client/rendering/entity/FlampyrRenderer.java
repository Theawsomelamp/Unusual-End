package net.sashakyotoz.unusualend.client.rendering.entity;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.client.rendering.entity.model.BabyFlampyrModel;
import net.sashakyotoz.unusualend.client.rendering.entity.model.FlampyrModel;
import net.sashakyotoz.unusualend.common.entity.custom.FlampyrEntity;

public class FlampyrRenderer extends MobEntityRenderer<FlampyrEntity, FlampyrModel<FlampyrEntity>> {
    private final FlampyrModel<FlampyrEntity> baseModel;
    private final FlampyrModel<FlampyrEntity> babyModel;
    private final Identifier TEXTURE = UnusualEnd.makeID("textures/entities/flampyr.png");
    private final Identifier BABY_TEXTURE = UnusualEnd.makeID("textures/entities/baby_flampyr.png");
    private final Identifier TEXTURE_EMISSIVE = UnusualEnd.makeID("textures/entities/flampyr_glow_layer.png");
    private final Identifier BABY_TEXTURE_EMISSIVE = UnusualEnd.makeID("textures/entities/baby_flampyr_glow.png");
    
    public FlampyrRenderer(EntityRendererFactory.Context context) {
        super(context, new FlampyrModel<>(context.getPart(FlampyrModel.LAYER_LOCATION)), 0.4f);
        this.baseModel = new FlampyrModel<>(context.getPart(FlampyrModel.LAYER_LOCATION));
        this.babyModel = new FlampyrModel<>(context.getPart(BabyFlampyrModel.LAYER_LOCATION));
        this.addFeature(new EyesFeatureRenderer<>(this) {
            @Override
            public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, FlampyrEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
                VertexConsumer vertexConsumer = entity.isBaby() ? vertexConsumers.getBuffer(RenderLayer.getEyes(BABY_TEXTURE_EMISSIVE)) : vertexConsumers.getBuffer(this.getEyesTexture());
                this.getContextModel().render(matrices, vertexConsumer, 15728640, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 1.0F);
            }

            @Override
            public RenderLayer getEyesTexture() {
                return RenderLayer.getEyes(TEXTURE_EMISSIVE);
            }
        });
    }

    @Override
    public void render(FlampyrEntity mobEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        this.model = mobEntity.isBaby() ? babyModel : baseModel;
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

    @Override
    public Identifier getTexture(FlampyrEntity entity) {
        return entity.isBaby() ? BABY_TEXTURE : TEXTURE;
    }
}
