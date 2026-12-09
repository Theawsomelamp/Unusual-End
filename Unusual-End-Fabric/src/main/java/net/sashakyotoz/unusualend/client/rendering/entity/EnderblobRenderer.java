
package net.sashakyotoz.unusualend.client.rendering.entity;


import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.client.rendering.entity.model.EnderBlobModel;
import net.sashakyotoz.unusualend.common.entity.custom.EnderblobEntity;

public class EnderblobRenderer extends MobEntityRenderer<EnderblobEntity, EnderBlobModel<EnderblobEntity>> {
	public EnderblobRenderer(EntityRendererFactory.Context context) {
		super(context, new EnderBlobModel<>(context.getPart(EnderBlobModel.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public Identifier getTexture(EnderblobEntity entity) {
		return UnusualEnd.makeID("textures/entities/enderblob.png");
	}
}
