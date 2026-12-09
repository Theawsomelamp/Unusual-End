package net.sashakyotoz.unusualend.client.rendering.entity;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.client.rendering.entity.model.EndstoneTrapperModel;
import net.sashakyotoz.unusualend.common.entity.custom.EndstoneTrapperEntity;

public class EndstoneTrapperRenderer extends EntityRenderer<EndstoneTrapperEntity> {
    private static final Identifier TEXTURE = UnusualEnd.makeID("textures/entities/endstone_trapper.png");
    private final EndstoneTrapperModel<EndstoneTrapperEntity> model;

    public EndstoneTrapperRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        this.model = new EndstoneTrapperModel<>(ctx.getPart(EndstoneTrapperModel.LAYER_LOCATION));
    }

    @Override
    public Identifier getTexture(EndstoneTrapperEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(EndstoneTrapperEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(entity.getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(180.0F));
        this.model.setAngles(entity, 0.0F, 0.0F, 0.0F, entity.getYaw(), entity.getPitch());
        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(this.model.getLayer(TEXTURE));
        this.model.render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 1.0F);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }
}
