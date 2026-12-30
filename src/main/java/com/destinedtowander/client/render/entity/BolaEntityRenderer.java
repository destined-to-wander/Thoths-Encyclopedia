package com.destinedtowander.client.render.entity;

import com.destinedtowander.client.ThothsEncyclopediaClient;
import com.destinedtowander.client.render.entity.models.BolaEntityModel;
import com.destinedtowander.common.entities.BolaEntity;
import com.google.common.collect.Lists;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

import java.util.List;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class BolaEntityRenderer extends EntityRenderer<BolaEntity> implements FeatureRendererContext<BolaEntity, BolaEntityModel> {
    protected final List<FeatureRenderer<BolaEntity, BolaEntityModel>> features = Lists.newArrayList();
    protected BolaEntityModel model;
    protected ModelPart core;
    private static final String STRING1 = "base";

    public BolaEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new BolaEntityModel(context.getPart(ThothsEncyclopediaClient.BOLA));
        features.add(new BolaWeightFeatureRenderer(this, 0));
        features.add(new BolaWeightFeatureRenderer(this, 1));
        features.add(new BolaWeightFeatureRenderer(this, 1));
    }

    @Override
    public BolaEntityModel getModel() {
        return model;
    }

    @Override
    public Identifier getTexture(BolaEntity entity) {
        return id("textures/entity/bola.png");
    }

    @Override
    public void render(BolaEntity entity, float yaw, float tickDelta, MatrixStack matrixStack, VertexConsumerProvider vertexConsumer, int light) {
        matrixStack.push();

        float rotation = entity.age + tickDelta;
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation * 50F));

        this.model.render(matrixStack, vertexConsumer.getBuffer(this.model.getLayer(this.getTexture(entity))), light,
            OverlayTexture.DEFAULT_UV, 1.0f, 1.0f, 1.0f, 1.0f);

        for (FeatureRenderer<BolaEntity, BolaEntityModel> feature : features) {
            feature.render(
                matrixStack,
                vertexConsumer,
                light,
                entity,
                0, 0, 0,
                entity.age + tickDelta,
                0, 0
            );
        }

        matrixStack.pop();

        super.render(entity, yaw, tickDelta, matrixStack, vertexConsumer, light);
    }
}
