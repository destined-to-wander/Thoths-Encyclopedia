package com.destinedtowander.common.items.hunter;

import com.destinedtowander.common.entities.BolaEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BolaItem extends Item {
    public BolaItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {

        ItemStack itemStack = user.getStackInHand(hand);
        world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_SNOWBALL_THROW, SoundCategory.PLAYERS, 0.5f, 0.4f / (world.getRandom().nextFloat() * 0.4f + 0.8f));

        if (!world.isClient) {
            BolaEntity bolaEntity = new BolaEntity(world, user, itemStack.copy());
            bolaEntity.setVelocity(user, user.getPitch(), user.getYaw(), 0.0f, 1.5f, 1.0f);
            world.spawnEntity(bolaEntity);
        }

        user.incrementStat(Stats.USED.getOrCreateStat(this));
        if (!user.getAbilities().creativeMode) itemStack.decrement(1);

        return TypedActionResult.success(itemStack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        NbtList nbtList;
        NbtCompound nbtCompound = stack.getSubNbt(BolaEffectManager.BOLA_KEY);
        if (nbtCompound == null)  return;

        if (!(nbtList = nbtCompound.getList(BolaEffectManager.WEIGHTS_KEY, NbtElement.COMPOUND_TYPE)).isEmpty()) {
            for (int i = 0; i < nbtList.size(); ++i) {
                NbtCompound weight = nbtList.getCompound(i);

                Identifier effectId = Identifier.tryParse(weight.getString(BolaEffectManager.WEIGHT_ID_KEY));
                if (effectId != null) tooltip.add(Text.translatable(effectId.toTranslationKey("bola.")).formatted(Formatting.GRAY));
            }
        }

        super.appendTooltip(stack, world, tooltip, context);
    }
}
