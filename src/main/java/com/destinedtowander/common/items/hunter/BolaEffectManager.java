package com.destinedtowander.common.items.hunter;

import com.destinedtowander.ThothsEncyclopedia;
import com.destinedtowander.common.entities.BolaEntity;
import com.destinedtowander.common.items.hunter.effects.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.potion.PotionUtil;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class BolaEffectManager {
    public static final String BOLA_KEY = "Bola";
    public static final String WEIGHT_ID_KEY = "Id";
    public static final String WEIGHTS_KEY = "WeightEffects";
    private static final Map<Identifier, Function<NbtCompound, IBolaEffect>> EFFECTS = new HashMap<>();

    public static void registerEffect(Identifier id, Function<NbtCompound, IBolaEffect> factory) {
        EFFECTS.put(id, factory);
    }

    static {
        registerEffect(id("flaming"), nbt -> new BolaFireEffect(nbt.getInt("Duration")));
        registerEffect(id("freezing"), nbt -> new BolaFreezingEffect(nbt.getInt("Duration")));
        registerEffect(id("explosion"), nbt -> new BolaExplosionEffect(nbt.getInt("Power"), nbt.getBoolean("Breaking")));
        registerEffect(id("potion"), nbt ->{
            List<StatusEffectInstance> effects = PotionUtil.getCustomPotionEffects(nbt.getCompound("Potion"));
            return new BolaPotionEffect(effects);
        });
    }

    public static void register() {
    }

    @Nullable
    public static IBolaEffect fromNbt(Identifier id, NbtCompound nbt) {
        Function<NbtCompound, IBolaEffect> factory = EFFECTS.get(id);
        return factory == null ? null : factory.apply(nbt);
    }

    public static void registerWeights() {
        BolaWeightEffects.register(
            Items.FLINT,
            stack -> new NbtCompound()
        );
        ///data get entity Player393 SelectedItem
        BolaWeightEffects.register(
            Items.FIRE_CHARGE,
            stack -> {
                NbtCompound nbt = new NbtCompound();
                nbt.putString("Id", id("flaming").toString());
                nbt.putInt("Duration", 5);
                return nbt;
            }
        );
        BolaWeightEffects.register(
            Items.SNOWBALL,
            stack -> {
                NbtCompound nbt = new NbtCompound();
                nbt.putString("Id", id("freezing").toString());
                nbt.putInt("Duration", 5);
                return nbt;
            }
        );
        BolaWeightEffects.register(
            Items.HEART_OF_THE_SEA,
            stack -> {
                NbtCompound nbt = new NbtCompound();
                nbt.putString("Id", id("potion").toString());
                nbt.put("Potion", new BolaPotionEffect(List.of(new StatusEffectInstance(StatusEffects.MINING_FATIGUE))).writeToNbt());
                return nbt;
            }
        );
    }

    public static class BolaEffectBuilder {
        public List<IBolaEffect> effects = new ArrayList<>();

        public BolaEffectBuilder add(IBolaEffect effect) {
            effects.add(effect);
            return this;
        }

        public List<IBolaEffect> getEffects() {
            return effects;
        }

        public static BolaEffectBuilder buildFromItem(ItemStack stack) {
            BolaEffectBuilder builder = new BolaEffectBuilder().add(new BolaPotionEffect(List.of(new StatusEffectInstance(StatusEffects.SLOWNESS, 20 * 30, 2))));

            NbtList list = getWeightNbt(stack);
            if (list == null) return builder;

            for (int i = 0; i < list.size(); i++) {
                NbtCompound effectNbt = list.getCompound(i);

                Identifier effectId = Identifier.tryParse(effectNbt.getString("Id"));
                if (!EFFECTS.containsKey(effectId)) continue;
                IBolaEffect effect = EFFECTS.get(effectId).apply(effectNbt);
                builder.add(effect);
            }

            return builder;
        }

        public static @Nullable NbtList getWeightNbt(ItemStack stack) {
            NbtCompound nbtCompound = stack.getSubNbt(BOLA_KEY);
            if (nbtCompound == null) return null;

            return nbtCompound.getList(WEIGHTS_KEY, NbtElement.COMPOUND_TYPE);
        }

        public void apply(LivingEntity target, BolaEntity bola) {
            if (target.getWorld().isClient()) return;
            for (IBolaEffect effect : effects) {

                effect.apply(bola.getOwner(), bola, target);
            }
        }
    }

    public static class BolaWeightEffects {
        private record WeightEffect(Predicate<ItemStack> predicate, Function<ItemStack, NbtCompound> factory) {}

        private static final List<WeightEffect> WEIGHTS = new ArrayList<>();

        public static void register(Predicate<ItemStack> predicate, Function<ItemStack, NbtCompound> factory) {
            WEIGHTS.add(new WeightEffect(predicate, factory));
        }

        public static void register(Item item, Function<ItemStack, NbtCompound> factory) {
            register(i -> i.isOf(item), factory);
        }

        @Nullable
        public static NbtCompound generateNbtForWeight(ItemStack stack) {
            for (WeightEffect effect : WEIGHTS) {
                if (effect.predicate.test(stack)) return effect.factory.apply(stack);
            }
            return null;
        }
    }
}
