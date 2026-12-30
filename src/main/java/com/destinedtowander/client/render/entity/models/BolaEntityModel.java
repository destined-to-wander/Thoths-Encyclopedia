package com.destinedtowander.client.render.entity.models;

import com.destinedtowander.common.entities.BolaEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;

public class BolaEntityModel extends EntityModel<BolaEntity> {
    private static final String STRING = "string";
    private static final String WEIGHT = "weight_";


    private final ModelPart string;

    public BolaEntityModel(ModelPart root) {
        this.string = root.getChild(STRING);
    }

    @Override
    public void setAngles(BolaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData main = modelPartData.addChild(STRING, ModelPartBuilder.create(), ModelTransform.of(0,0,0,0,0,0));

        ModelPartData string_r1 = main.addChild("string_r1", ModelPartBuilder.create()
            .uv(-1, 24)
                .cuboid(-8.0F, 2.0F, -0.5F, 8.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.rotation(0.0F, -2.0944F, 0.0F));

        ModelPartData string_r2 = main.addChild("string_r2", ModelPartBuilder.create()
            .uv(-1, 24)
                .cuboid(-8.0F, 2.0F, -0.5F, 8.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.rotation(0.0F, 2.0944F, 0.0F));

        ModelPartData string_r3 = main.addChild("string_r3", ModelPartBuilder.create()
            .uv(-1, 24)
                .cuboid(-8.0F, 2.0F, -0.5F, 8.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.NONE);

        ModelPartData weight_r1 = main.addChild(WEIGHT + "1", ModelPartBuilder.create()
            .uv(0, 16)
                .cuboid( -2.0F, 0, -2.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.of(5.0F, 0.0F, 8.6621F, 0.0F, -1.0472F, 0.0F));

        ModelPartData weight_r2 = main.addChild(WEIGHT + "2", ModelPartBuilder.create()
            .uv(0, 8)
                .cuboid( -2.0F, 0, -4.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.of(4.0F, 0.0F, -6.93F, 0.0F, -0.5236F, 0.0F));

        ModelPartData weight_r3 = main.addChild(WEIGHT + "3", ModelPartBuilder.create()
            .uv(0, 0)
                .cuboid(-12.0F, 0, -2.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 0.0F, 0));

        return TexturedModelData.of(modelData, 16, 32);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
        string.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
    }
}
