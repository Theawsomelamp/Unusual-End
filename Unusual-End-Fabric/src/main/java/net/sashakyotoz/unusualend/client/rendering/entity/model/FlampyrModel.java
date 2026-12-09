package net.sashakyotoz.unusualend.client.rendering.entity.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.sashakyotoz.unusualend.UnusualEnd;

// Made with Blockbench 4.7.1
// Paste this class into your mod and generate all required imports
public class FlampyrModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in
    // the entity renderer and passed into this model's constructor
    public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(UnusualEnd.makeID("flampyr"), "main");
    public final ModelPart torso;
    public final ModelPart left_wing;
    public final ModelPart right_wing;

    public FlampyrModel(ModelPart root) {
        this.torso = root.getChild("torso");
        this.left_wing = root.getChild("left_wing");
        this.right_wing = root.getChild("right_wing");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData partdefinition = meshdefinition.getRoot();
        ModelPartData torso = partdefinition.addChild("torso", ModelPartBuilder.create().uv(17, 53).cuboid(-2.0F, -3.25F, -6.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, 0.0F));
        ModelPartData right_leg_r1 = torso.addChild("right_leg_r1", ModelPartBuilder.create().uv(0, 57).cuboid(-3.0F, -3.25F, -3.0F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, 6.0F, 0.0F, -0.1642F, 0.0594F, 0.3442F));
        ModelPartData right_leg_r2 = torso.addChild("right_leg_r2", ModelPartBuilder.create().uv(0, 57).cuboid(3.0F, -3.25F, -3.0F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, 6.0F, 0.0F, -0.1666F, -0.0522F, -0.3011F));
        ModelPartData antenna_r1 = torso.addChild("antenna_r1", ModelPartBuilder.create().uv(-2, 59).cuboid(0.0F, -0.75F, -1.0F, 4.0F, 0.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.of(-2.0F, -3.25F, -7.0F, -0.7854F, 0.0F, 0.0F));
        ModelPartData torso_r1 = torso.addChild("torso_r1", ModelPartBuilder.create().uv(1, 31).cuboid(-1.5F, -8.0F, 1.0F, 3.0F, 3.0F, 2.0F, new Dilation(0.0F)).uv(16, 20)
                .cuboid(-2.5F, -9.0F, 1.0F, 5.0F, 5.0F, 3.0F, new Dilation(0.0F)).uv(3, 42).cuboid(-2.5F, -9.0F, -5.0F, 5.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 6.0F, 1.0F, -0.1745F, 0.0F, 0.0F));
        ModelPartData left_wing = partdefinition.addChild("left_wing", ModelPartBuilder.create(), ModelTransform.pivot(1.5F, 15.5F, -2.0F));
        ModelPartData left_wing_r1 = left_wing.addChild("left_wing_r1", ModelPartBuilder.create().uv(25, 40).cuboid(-1.5F, 0.25F, -4.0F, 7.0F, 0.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.of(1.0F, 0.5F, 4.0F, -0.1745F, 0.0F, -0.1745F));
        ModelPartData right_wing = partdefinition.addChild("right_wing", ModelPartBuilder.create(), ModelTransform.pivot(-1.5F, 15.5F, -2.0F));
        ModelPartData right_wing_r1 = right_wing.addChild("right_wing_r1", ModelPartBuilder.create().uv(14, 35).cuboid(-6.25F, 0.25F, -4.0F, 7.0F, 0.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.of(-0.25F, 0.5F, 4.0F, -0.1745F, 0.0F, 0.1745F));
        return TexturedModelData.of(meshdefinition, 64, 64);
    }

    @Override
    public void render(MatrixStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        torso.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.right_wing.pitch = (MathHelper.sin(ageInTicks * 0.6F) * 0.6F);
        this.left_wing.pitch = (MathHelper.sin(ageInTicks * 0.6F) * 0.6F);
    }
}
