package net.sashakyotoz.unusualend.client.rendering.entity.model;


import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.sashakyotoz.unusualend.UnusualEnd;

// Made with Blockbench 4.7.4
public class EnderBlobModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(UnusualEnd.makeID("ender_blob"), "main");
	public final ModelPart body1;
	public final ModelPart body2;
	public final ModelPart body3;
	public final ModelPart body4;

	public EnderBlobModel(ModelPart root) {
		this.body1 = root.getChild("body1");
		this.body2 = root.getChild("body2");
		this.body3 = root.getChild("body3");
		this.body4 = root.getChild("body4");
	}

	public static TexturedModelData getTexturedModelData()  {
		ModelData meshdefinition = new ModelData();
		ModelPartData partdefinition = meshdefinition.getRoot();
		ModelPartData body1 = partdefinition.addChild("body1",
				ModelPartBuilder.create().uv(0, 13).cuboid(-4.0F, -2.0F, -4.0F, 8.0F, 5.0F, 4.0F, new Dilation(0.0F)).uv(0, 0).cuboid(-5.0F, -3.0F, 0.0F, 10.0F, 6.0F, 7.0F, new Dilation(0.0F)).uv(0, 22)
						.cuboid(-4.0F, -2.0F, 7.0F, 8.0F, 5.0F, 2.0F, new Dilation(0.0F)).uv(20, 22).cuboid(-2.0F, 0.0F, 9.0F, 4.0F, 3.0F, 2.0F, new Dilation(0.0F)),
				ModelTransform.pivot(0.0F, 21.0F, -3.5F));
		ModelPartData body2 = partdefinition.addChild("body2", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 20.0F, 0.0F));
		ModelPartData body3 = partdefinition.addChild("body3", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 21.0F, 3.0F));
		ModelPartData body4 = partdefinition.addChild("body4", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 22.0F, 4.0F));
		return TexturedModelData.of(meshdefinition, 64, 64);
	}

	@Override
	public void render(MatrixStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.body1.pitch = (MathHelper.sin(ageInTicks * 0.3F + 1) * 0.05F) + ((headPitch * 0.017453292F) / 2);
		this.body1.roll = (MathHelper.sin(ageInTicks * 0.6F + 1) * 0.05F);
		this.body1.yaw = (netHeadYaw * 0.017453292F / 2);
	}
}
