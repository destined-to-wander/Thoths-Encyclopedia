package com.destinedtowander.mixin.bola.client;

import net.minecraft.client.render.model.ModelLoader;
import net.minecraft.client.render.model.json.JsonUnbakedModel;
import net.minecraft.client.render.model.json.ModelOverride;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.LinkedList;
import java.util.List;

import static com.destinedtowander.ThothsEncyclopedia.id;

@Mixin(ModelLoader.class)
public abstract class ModelLoaderMixin {
    @Unique
    private static final Identifier CROSSBOW = new Identifier("item/crossbow");

    @Inject(
        method = {"loadModelFromJson"},
        at = {@At("RETURN")}
    )
    private void crossbowBolaModel(Identifier id, CallbackInfoReturnable<JsonUnbakedModel> cir) {
        if (id.equals(CROSSBOW)) {
            List<ModelOverride.Condition> conditions = new LinkedList<>();
            conditions.add(new ModelOverride.Condition(new Identifier("charged"), 1.0F));
            conditions.add(new ModelOverride.Condition(id("bola"), 1.0F));
            cir.getReturnValue().getOverrides().add(new ModelOverride(id("item/crossbow_bola"), conditions));
        }
    }
}
