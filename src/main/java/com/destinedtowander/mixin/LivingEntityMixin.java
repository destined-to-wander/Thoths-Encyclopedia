package com.destinedtowander.mixin;

import com.destinedtowander.common.infrastructure.ILivingEntityIncurable;
import com.destinedtowander.common.effects.IncurableEffect;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Iterator;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements ILivingEntityIncurable {
	@Unique
	int riptideLevelForGrace = 4; // for config when I eventually add it

	@Unique
	public boolean command = false;

	@Override
	public void thothpedia$setCommand(boolean value) {
		command = value;
	}

	@Unique
	boolean skip = false;

	@Unique
	int iterations = 0;

	public LivingEntityMixin(EntityType<? extends LivingEntity> type, World world) {
		super(type, world);
	}

	@Shadow
	public abstract ItemStack getStackInHand(Hand hand);

	@Shadow
	public abstract boolean addStatusEffect(StatusEffectInstance effect);

	@Shadow
	public abstract boolean hasStatusEffect(StatusEffect effect);

	@Inject(at = @At("HEAD"), method = "tick")
	private void riptide(CallbackInfo info) {
		ItemStack stack;
		if (this.getStackInHand(Hand.MAIN_HAND).getItem() != Items.ENCHANTED_BOOK){
			stack = this.getStackInHand(Hand.MAIN_HAND);
		} else if (this.getStackInHand(Hand.OFF_HAND).getItem() != Items.ENCHANTED_BOOK){
			stack = this.getStackInHand(Hand.OFF_HAND);
		} else {
			return;
		}

		int riptideLevel = EnchantmentHelper.getLevel(Enchantments.RIPTIDE, stack);
		if (riptideLevel >= riptideLevelForGrace && !this.hasStatusEffect(StatusEffects.DOLPHINS_GRACE)){
			this.addStatusEffect(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE,-1,1,true,false));
		}
	}

	@WrapWithCondition(method = "clearStatusEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;onStatusEffectRemoved(Lnet/minecraft/entity/effect/StatusEffectInstance;)V"))
	private boolean noCallbackOnIncurable(LivingEntity instance, StatusEffectInstance effect, @Local Iterator<StatusEffectInstance> iterator, @Local boolean bl) {
		skip = !command && effect.getEffectType() instanceof IncurableEffect;
		if (!skip) iterations++;
		return !skip;
	}

	@WrapWithCondition(method = "clearStatusEffects", at = @At(value = "INVOKE", target = "Ljava/util/Iterator;remove()V"))
	private boolean keepIncurable(Iterator<StatusEffectInstance> instance) {
		boolean shouldRemove = !skip;
		skip = false;
		return shouldRemove;
	}

	@ModifyReturnValue(method = "clearStatusEffects", at = @At("RETURN"))
	private boolean returnCorrectValue(boolean original) {
		command = false;
		return iterations > 0;
	}
}