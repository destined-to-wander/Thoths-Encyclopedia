package com.destinedtowander.mixin.befoul;

import com.destinedtowander.common.index.ModEffects;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.luxintrus.befoul.common.entity.BlotEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BlotEntity.class)
public abstract class BlotEntityClassMixin extends TameableEntity {
    protected BlotEntityClassMixin(EntityType<? extends TameableEntity> entityType, World world) {
        super(entityType, world);
    }

    @WrapMethod(method = "mobGriefingEnabled")
    private boolean allowGriefingDeath(Operation<Boolean> original) {
        LivingEntity owner = this.getOwner();

        if ((owner != null && owner.hasStatusEffect(ModEffects.ABERRATION)) || this.hasStatusEffect(ModEffects.ABERRATION)) return true;

        return original.call();
    }
}
