package net.sashakyotoz.unusualend.client.rendering.entity.model;


import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.common.entity.custom.FlampyrEntity;

public class BabyFlampyrModel<T extends FlampyrEntity> extends FlampyrModel<T> {
    public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(UnusualEnd.makeID("baby_flampyr"), "main");
    private final ModelPart body;
    private final ModelPart left_wing;
    private final ModelPart right_wing;

    public BabyFlampyrModel(ModelPart root) {
        super(root);
        this.body = root.getChild("torso");
        this.left_wing = root.getChild("left_wing");
        this.right_wing = root.getChild("right_wing");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData partdefinition = meshdefinition.getRoot();

        ModelPartData body = partdefinition.addChild("torso", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F))
                .uv(0, 8).cuboid(-1.5F, -3.5F, -1.5F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData cube_r1 = body.addChild("cube_r1", ModelPartBuilder.create().uv(-1, 14).cuboid(-2.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -4.25F, -2.25F, -0.7854F, 0.0F, 0.0F));

        ModelPartData left_wing = partdefinition.addChild("left_wing", ModelPartBuilder.create().uv(11, 12).cuboid(-0.5F, 0.0F, -1.0F, 1.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(2.5F, 23.0F, 0.0F));

        ModelPartData right_wing = partdefinition.addChild("right_wing", ModelPartBuilder.create().uv(11, 12).mirrored().cuboid(-0.5F, 0.0F, -1.0F, 1.0F, 0.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.pivot(-2.5F, 23.0F, 0.0F));

        return TexturedModelData.of(meshdefinition, 16, 16);
    }

    @Override
    public void setAngles(FlampyrEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.right_wing.pitch = (MathHelper.sin(ageInTicks * 0.6F) * 0.6F);
        this.left_wing.pitch = (MathHelper.sin(ageInTicks * 0.6F) * 0.6F);
    }

    @Override
    public void render(MatrixStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}