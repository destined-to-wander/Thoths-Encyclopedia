package com.destinedtowander.client.render.entity;

import com.destinedtowander.common.entities.BolaEntity;
import com.destinedtowander.client.render.entity.models.BolaEntityModel;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;

public class BolaWeightFeatureRenderer extends FeatureRenderer<BolaEntity, BolaEntityModel> {
    private final int index;

    public BolaWeightFeatureRenderer(FeatureRendererContext<BolaEntity,BolaEntityModel> context, int index) {
        super(context);
        this.index = index;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, BolaEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        ItemStack bola = entity.getItem();
    }
}
