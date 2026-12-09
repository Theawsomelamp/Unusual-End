package net.sashakyotoz.unusualend.client.rendering.entity.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.sashakyotoz.unusualend.UnusualEnd;

// Made with Blockbench 4.8.3
public class EnderlingModel<T extends LivingEntity> extends SinglePartEntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(UnusualEnd.makeID("enderling"), "main");
	public final ModelPart root;
	public final ModelPart head;
	public final ModelPart body;
	public final ModelPart rightWing;
	public final ModelPart leftWing;
	public final ModelPart rightArm;
	public final ModelPart leftArm;

	public EnderlingModel(ModelPart root) {
		this.root = root.getChild(EntityModelPartNames.ROOT);
		this.body = this.root.getChild(EntityModelPartNames.BODY);
		this.rightWing = this.root.getChild(EntityModelPartNames.RIGHT_WING);
		this.leftWing = this.root.getChild(EntityModelPartNames.LEFT_WING);
		this.rightArm = this.rightWing.getChild(EntityModelPartNames.RIGHT_ARM);
		this.leftArm = this.leftWing.getChild(EntityModelPartNames.LEFT_ARM);
		this.head = this.root.getChild(EntityModelPartNames.HEAD);
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData meshdefinition = new ModelData();
		ModelPartData partdefinition = meshdefinition.getRoot();
		ModelPartData root = partdefinition.addChild(EntityModelPartNames.ROOT, ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 16.0F, 0.0F));
		ModelPartData head = root.addChild(EntityModelPartNames.HEAD, ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 6.0F, -2.0F));
		ModelPartData head2_r1 = head.addChild("head2_r1", ModelPartBuilder.create().uv(0, 22).cuboid(-4.0F, -1.9569F, -1.0227F, 8.0F, 7.0F, 7.0F, new Dilation(0.0F)),
				ModelTransform.of(0.0F, 0.5F, -0.5F, 1.6144F, 0.0F, 0.0F));
		ModelPartData body = root.addChild(EntityModelPartNames.BODY, ModelPartBuilder.create(), ModelTransform.of(0.0F, 16.5F, 0.0F, 1.5708F, 0.0F, 0.0F));
		ModelPartData body_r1 = body.addChild("body_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -0.0837F, -7.7945F, 8.0F, 5.0F, 17.0F, new Dilation(-0.1F)),
				ModelTransform.of(0.0F, 0.0F, 0.0F, 0.3054F, 0.0F, 0.0F));
		ModelPartData right_wing = root.addChild(EntityModelPartNames.RIGHT_WING, ModelPartBuilder.create(), ModelTransform.of(-5.0F, 9.25F, -0.5F, 1.5708F, 0.0F, 0.0F));
		ModelPartData right_arm = right_wing.addChild(EntityModelPartNames.RIGHT_ARM, ModelPartBuilder.create().uv(33, 0).cuboid(-0.9F, -0.9695F, -7.8824F, 2.0F, 2.0F, 10.0F, new Dilation(0.0F)),
				ModelTransform.of(0.0F, 0.0F, -0.5F, -0.4363F, 0.0F, 0.0F));
		ModelPartData left_wing = root.addChild(EntityModelPartNames.LEFT_WING, ModelPartBuilder.create(), ModelTransform.of(5.0F, 9.25F, -0.5F, 1.5708F, 0.0F, 0.0F));
		ModelPartData left_arm = left_wing.addChild(EntityModelPartNames.LEFT_ARM, ModelPartBuilder.create().uv(20, 26).cuboid(-1.1F, -1.3536F, -7.9393F, 2.0F, 2.0F, 10.0F, new Dilation(0.0F)),
				ModelTransform.of(0.0F, 0.0F, -0.5F, -0.7854F, 0.0F, 0.0F));
		return TexturedModelData.of(meshdefinition, 64, 64);
	}

	@Override
	public void render(MatrixStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		rightWing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leftWing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void setAngles(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.rightWing.pitch = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * limbSwingAmount;
		this.head.yaw = netHeadYaw / (180F / (float) Math.PI);
		this.head.pitch = headPitch / (180F / (float) Math.PI);
		this.leftWing.pitch = MathHelper.cos(limbSwing * 0.6662F) * limbSwingAmount;
	}

	@Override
	public ModelPart getPart() {
		return this.root;
	}

	public ModelPart getHead() {
		return this.head;
	}
}
