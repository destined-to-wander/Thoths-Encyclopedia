package com.destinedtowander.mixin.aberration;

import com.destinedtowander.common.infrastructure.IAberratedSculkShrieker;
import com.destinedtowander.common.index.ModEffects;
import com.destinedtowander.common.index.ModItems;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.luxintrus.befoul.common.block.BefoulCandleBlock;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.EndPortalFrameBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.SculkShriekerBlockEntity;
import net.minecraft.entity.*;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.dimension.DimensionTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.security.Provider;
import java.util.Optional;
import java.util.function.Supplier;

@Mixin(SculkShriekerBlockEntity.class)
public abstract class SculkShriekerBlockEntityMixin extends BlockEntity {
    @Shadow
    private int warningLevel;

    public SculkShriekerBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @WrapMethod(method = "canWarn")
    private boolean thothpedia$alwaysShriekWhenAberrated(ServerWorld world, Operation<Boolean> original) {
        return original.call(world) || getCachedState().get(IAberratedSculkShrieker.ABERRATED);
    }

    @WrapOperation(method = "playWarningSound", at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;get(I)Ljava/lang/Object;"))
    private Object thothpedia$noWarningWhenAberrated(Int2ObjectMap instance, int i, Operation<Object> original) {
        SoundEvent soundEvent = SoundEvents.BLOCK_BELL_RESONATE;
        if (!getCachedState().get(IAberratedSculkShrieker.ABERRATED)) soundEvent = (SoundEvent) original.call(instance, i);
        return soundEvent;
    }

    @Inject(method = "shriek(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/server/network/ServerPlayerEntity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/entity/SculkShriekerBlockEntity;shriek(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/Entity;)V"))
    private void thothpedia$aberratePlayerWhenSteppingOn(ServerWorld world, ServerPlayerEntity player, CallbackInfo ci) {
        if (getCachedState().get(IAberratedSculkShrieker.ABERRATED)) player.addStatusEffect(new StatusEffectInstance(ModEffects.ABERRATION, 20 * 60 * 30, 0, true, true));
    }

    @WrapOperation(method = "warn", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/mob/WardenEntity;addDarknessToClosePlayers(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/entity/Entity;I)V"))
    private void thothpedia$inflictAberratedOnNearbyEntities(ServerWorld world, Vec3d pos, Entity entity, int range, Operation<Void> original) {
        if (!getCachedState().get(IAberratedSculkShrieker.ABERRATED)) {
            original.call(world, pos, entity, range);
            return;
        }

        Supplier<StatusEffectInstance> aberrated = () -> new StatusEffectInstance(ModEffects.ABERRATION, 20 * 30, 0, true, true);

        StatusEffectUtil.addEffectToPlayersWithinDistance(world, entity, pos, range, aberrated.get(), 20 * 30);

        for (LivingEntity target : world.getEntitiesByClass(
            LivingEntity.class,
            Box.of(pos, range * 2.0, range * 2.0, range * 2.0),
            livingEntity -> livingEntity.isAlive()
                && !(livingEntity instanceof PlayerEntity)
                && pos.isInRange(livingEntity.getPos(), range)
        )) {
            target.addStatusEffect(aberrated.get());
        }

        for (ItemEntity target : world.getEntitiesByClass(
            ItemEntity.class,
            Box.of(pos, range * 2.0, range * 2.0, range * 2.0),
            item -> {
                if (!pos.isInRange(item.getPos(), range) || !item.getStack().isOf(ModItems.ASTRAL_ESSENCE) || item.getStack().getCount() < 16) return false;
                if (world.getDimensionKey().equals(DimensionTypes.THE_END)) return true;
                BlockPos itemBlock = item.getBlockPos();

                int activePortalFrames = 0;
                for (int x = -4; x < 4; x++) {
                    for (int z = -4; z < 4; z++) {
                        BlockState state = world.getBlockState(itemBlock.add(x,0,z));
                        if (state.getBlock().equals(Blocks.END_PORTAL_FRAME) && state.get(EndPortalFrameBlock.EYE)) activePortalFrames++;
                    }
                }
                return activePortalFrames >= 12;
            }
        )) {
            int stackSize;
            for (stackSize = target.getStack().getCount(); stackSize >= 16; stackSize -= 16) {
                world.spawnEntity(new ItemEntity(world, target.getX(), target.getY(), target.getZ(), new ItemStack(ModItems.CATATHEIONE)));
            }
            if (stackSize <= 0) target.discard();
            else target.setStack(target.getStack().copyWithCount(stackSize));
        }
    }

    @WrapOperation(method = "trySpawnWarden", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LargeEntitySpawnHelper;trySpawnAt(Lnet/minecraft/entity/EntityType;Lnet/minecraft/entity/SpawnReason;Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/BlockPos;IIILnet/minecraft/entity/LargeEntitySpawnHelper$Requirements;)Ljava/util/Optional;"))
    private <T extends MobEntity> Optional<T> thothpedia$aberrateIfConditionsMet(EntityType<T> entityType, SpawnReason reason, ServerWorld world, BlockPos pos, int tries, int horizontalRange, int verticalRange, LargeEntitySpawnHelper.Requirements requirements, Operation<Optional<T>> original) {
        if (getCachedState().get(IAberratedSculkShrieker.ABERRATED)) return Optional.empty();
        Optional<T> warden = original.call(entityType, reason, world, pos, tries, horizontalRange, verticalRange, requirements);
        if (warden.isPresent()) return warden;
        if (BefoulCandleBlock.isAffectedByCursedCandle(pos, world) && BefoulCandleBlock.isAffectedByWardingCandle(pos, world)) {
            world.setBlockState(pos, getCachedState().with(IAberratedSculkShrieker.ABERRATED, true));

            warningLevel = 4;
        }
        return Optional.empty();
    }
}
