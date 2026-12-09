package net.sashakyotoz.unusualend.client.rendering.entity.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelPartNames;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.sashakyotoz.unusualend.UnusualEnd;

// Made with Blockbench 4.2.4
// Paste this class into your mod and generate all required imports
public class EndstoneTrapperModel<T extends Entity> extends SinglePartEntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in
    // the entity renderer and passed into this model's constructor
    public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(UnusualEnd.makeID("endstone_trapper"), "main");
    public final ModelPart root;
    public final ModelPart head;
    public final ModelPart body;
    public final ModelPart left_arm;
    public final ModelPart right_arm;

    public EndstoneTrapperModel(ModelPart root) {
        this.root = root.getChild(EntityModelPartNames.ROOT);
        this.head = this.root.getChild("head");
        this.body = this.root.getChild("body");
        this.left_arm = this.root.getChild("left_arm");
        this.right_arm = this.root.getChild("right_arm");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData partdefinition = meshdefinition.getRoot();
        ModelPartData root = partdefinition.addChild(EntityModelPartNames.ROOT, ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 16.0F, 0.0F));
        ModelPartData head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.pivot(-0.6667F, 3.5F, -1.6667F));
        ModelPartData head2_r1 = head.addChild("head2_r1", ModelPartBuilder.create().uv(0, 17).cuboid(-4.0F, -4.5F, -5.5F, 8.0F, 7.0F, 6.0F, new Dilation(0.0F)),
                ModelTransform.of(0.6667F, 11.0F, -0.3333F, -1.5708F, 0.0F, 0.0F));
        ModelPartData body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.of(0.0F, 16.5F, 0.0F, 1.5708F, 0.0F, 0.0F));
        ModelPartData body_r1 = body.addChild("body_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -1.6112F, -3.5979F, 8.0F, 12.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        ModelPartData left_arm = root.addChild("left_arm", ModelPartBuilder.create().uv(28, 12).cuboid(4.0F, -18.0F, -2.5F, 2.0F, 10.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        ModelPartData right_arm = root.addChild("right_arm", ModelPartBuilder.create().uv(26, 0).cuboid(-6.0F, -18.0F, -2.5F, 2.0F, 10.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        return TexturedModelData.of(meshdefinition, 64, 64);
    }

    @Override
    public void render(MatrixStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
    }
}
