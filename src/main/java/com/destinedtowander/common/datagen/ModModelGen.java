package com.destinedtowander.common.datagen;

import com.destinedtowander.common.infrastructure.IAberratedSculkShrieker;
import com.destinedtowander.common.index.ModBlocks;
import com.destinedtowander.common.index.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.client.*;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;

import static com.destinedtowander.ThothsEncyclopedia.MOD_ID;
import static com.destinedtowander.ThothsEncyclopedia.id;
import static net.minecraft.data.client.TextureMap.getSubId;

public class ModModelGen extends FabricModelProvider {
    public ModModelGen(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        Models.GENERATED.upload(
            id("item/quiver"),
            TextureMap.layer0(id("item/quiver")),
            generator.writer
        );
        generator.register(ModItems.BOLA, Models.GENERATED);
        generator.register(ModItems.ASTRAL_ESSENCE, Models.GENERATED);
        generator.register(ModItems.RAW_SCULKSTEEL, Models.GENERATED);
        generator.register(ModItems.SCULKSTEEL_INGOT, Models.GENERATED);
        generator.register(ModItems.WAYWARD_MEDLEY, Models.GENERATED);
        generator.register(ModItems.WAYWARD_CLOTH, Models.GENERATED);
        generator.register(ModItems.WANDERERS_HELMET, Models.GENERATED);
        generator.register(ModItems.WANDERERS_CHESTPLATE, Models.GENERATED);
        generator.register(ModItems.WANDERERS_LEGGINGS, Models.GENERATED);
        generator.register(ModItems.WANDERERS_BOOTS, Models.GENERATED);
        generator.register(ModItems.CATATHEIONE, Models.GENERATED);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator generator) {
        generator.registerSimpleCubeAll(ModBlocks.SCULK_CHARGED_AMALGAM);

        final Identifier PlayerChargeModelId = TexturedModel.CUBE_BOTTOM_TOP.upload(ModBlocks.PLAYER_CHARGE, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.PLAYER_CHARGE, PlayerChargeModelId));
        generator.registerParentedItemModel(ModBlocks.PLAYER_CHARGE, PlayerChargeModelId);

        // Aberrated Shrieker
        Identifier AberratedShriekerMap = Models.TEMPLATE_SCULK_SHRIEKER.upload(Blocks.SCULK_SHRIEKER,"_aberrated", new TextureMap()
            .put(TextureKey.PARTICLE, getSubId(Blocks.SCULK_SHRIEKER, "_bottom"))
            .put(TextureKey.SIDE, getSubId(Blocks.SCULK_SHRIEKER, "_side"))
            .put(TextureKey.TOP, getSubId(Blocks.SCULK_SHRIEKER, "_top"))
            .put(TextureKey.INNER_TOP, new Identifier(MOD_ID, Registries.BLOCK.getId(Blocks.SCULK_SHRIEKER).getPath()).withPath(p -> "block/" + p + "_aberrated_inner_top"))
            .put(TextureKey.BOTTOM, getSubId(Blocks.SCULK_SHRIEKER, "_bottom")), generator.modelCollector);

        Identifier identifier = Models.TEMPLATE_SCULK_SHRIEKER.upload(Blocks.SCULK_SHRIEKER, TextureMap.sculkShrieker(false), generator.modelCollector);
        Identifier identifier2 = Models.TEMPLATE_SCULK_SHRIEKER.upload(Blocks.SCULK_SHRIEKER, "_can_summon", TextureMap.sculkShrieker(true), generator.modelCollector);

        BlockStateVariantMap shriekerMap = BlockStateVariantMap.create(Properties.CAN_SUMMON, IAberratedSculkShrieker.ABERRATED)
            .register(true, true, BlockStateVariant.create().put(VariantSettings.MODEL, AberratedShriekerMap))
            .register(false, true, BlockStateVariant.create().put(VariantSettings.MODEL, AberratedShriekerMap))
            .register(true, false, BlockStateVariant.create().put(VariantSettings.MODEL, identifier2))
            .register(false, false, BlockStateVariant.create().put(VariantSettings.MODEL, identifier));

        generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(Blocks.SCULK_SHRIEKER).coordinate(shriekerMap));

        generator.registerParentedItemModel(ModItems.ABERRATED_SHRIEKER, AberratedShriekerMap);

        // Cinnamon
        generator.registerSimpleCubeAll(ModBlocks.CINNAMON_PLANKS);
        final TextureMap cinnamonPlanksTexture = TextureMap.all(id("block/cinnamon_planks"))
            .put(TextureKey.PARTICLE,id("block/cinnamon_planks"));
        generator.registerLog(ModBlocks.CINNAMON_LOG)
            .log(ModBlocks.CINNAMON_LOG)
            .wood(ModBlocks.CINNAMON_WOOD);
        generator.registerLog(ModBlocks.STRIPPED_CINNAMON_LOG)
            .log(ModBlocks.STRIPPED_CINNAMON_LOG)
            .wood(ModBlocks.STRIPPED_CINNAMON_WOOD);

        final Identifier cinnamonPressurePlate = Models.PRESSURE_PLATE_UP.upload(ModBlocks.CINNAMON_PRESSURE_PLATE, cinnamonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createPressurePlateBlockState(ModBlocks.CINNAMON_PRESSURE_PLATE,
            cinnamonPressurePlate,
            Models.PRESSURE_PLATE_DOWN.upload(ModBlocks.CINNAMON_PRESSURE_PLATE, cinnamonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.CINNAMON_PRESSURE_PLATE, cinnamonPressurePlate);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceBlockState(ModBlocks.CINNAMON_FENCE,
            Models.FENCE_POST.upload(ModBlocks.CINNAMON_FENCE, cinnamonPlanksTexture, generator.modelCollector),
            Models.FENCE_SIDE.upload(ModBlocks.CINNAMON_FENCE, cinnamonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.CINNAMON_FENCE, Models.FENCE_INVENTORY.upload(ModBlocks.CINNAMON_FENCE, cinnamonPlanksTexture, generator.modelCollector));

        final Identifier cinnamonFenceGateModel = Models.TEMPLATE_FENCE_GATE.upload(ModBlocks.CINNAMON_FENCE_GATE, cinnamonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceGateBlockState(ModBlocks.CINNAMON_FENCE_GATE,
            Models.TEMPLATE_FENCE_GATE_OPEN.upload(ModBlocks.CINNAMON_FENCE_GATE, cinnamonPlanksTexture, generator.modelCollector),
            cinnamonFenceGateModel,
            Models.TEMPLATE_FENCE_GATE_WALL_OPEN.upload(ModBlocks.CINNAMON_FENCE_GATE, cinnamonPlanksTexture, generator.modelCollector),
            Models.TEMPLATE_FENCE_GATE_WALL.upload(ModBlocks.CINNAMON_FENCE_GATE, cinnamonPlanksTexture, generator.modelCollector),
            false
        ));
        generator.registerParentedItemModel(ModBlocks.CINNAMON_FENCE_GATE, cinnamonFenceGateModel);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createButtonBlockState(ModBlocks.CINNAMON_BUTTON,
            Models.BUTTON.upload(ModBlocks.CINNAMON_BUTTON, cinnamonPlanksTexture, generator.modelCollector),
            Models.BUTTON_PRESSED.upload(ModBlocks.CINNAMON_BUTTON, cinnamonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.CINNAMON_BUTTON, Models.BUTTON_INVENTORY.upload(ModBlocks.CINNAMON_BUTTON, cinnamonPlanksTexture, generator.modelCollector));

        final Identifier cinnamonStairsModel = Models.STAIRS.upload(ModBlocks.CINNAMON_STAIRS, cinnamonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createStairsBlockState(ModBlocks.CINNAMON_STAIRS,
            Models.INNER_STAIRS.upload(ModBlocks.CINNAMON_STAIRS, cinnamonPlanksTexture, generator.modelCollector),
            cinnamonStairsModel,
            Models.OUTER_STAIRS.upload(ModBlocks.CINNAMON_STAIRS, cinnamonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.CINNAMON_STAIRS, cinnamonStairsModel);

        final Identifier cinnamonSlabModel = Models.SLAB.upload(ModBlocks.CINNAMON_SLAB, cinnamonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSlabBlockState(ModBlocks.CINNAMON_SLAB,
            cinnamonSlabModel,
            Models.SLAB_TOP.upload(ModBlocks.CINNAMON_SLAB, cinnamonPlanksTexture, generator.modelCollector),
            id("block/cinnamon_planks")
        ));
        generator.registerParentedItemModel(ModBlocks.CINNAMON_SLAB, cinnamonSlabModel);

        generator.registerDoor(ModBlocks.CINNAMON_DOOR);
        generator.registerOrientableTrapdoor(ModBlocks.CINNAMON_TRAPDOOR);
        generator.registerSingleton(ModBlocks.CINNAMON_LEAVES, TexturedModel.LEAVES);

        generator.registerHangingSign(ModBlocks.STRIPPED_CINNAMON_LOG, ModBlocks.CINNAMON_HANGING_SIGN, ModBlocks.CINNAMON_WALL_HANGING_SIGN);

        Identifier cinnamonSignModel = Models.PARTICLE.upload(ModBlocks.CINNAMON_SIGN, TextureMap.particle(ModBlocks.CINNAMON_PLANKS), generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CINNAMON_SIGN, cinnamonSignModel));
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CINNAMON_WALL_SIGN, cinnamonSignModel));
        generator.registerItemModel(ModBlocks.CINNAMON_SIGN.asItem());
        generator.excludeFromSimpleItemModelGeneration(ModBlocks.CINNAMON_WALL_SIGN);

        generator.registerFlowerPotPlant(ModBlocks.CINNAMON_SAPLING, ModBlocks.POTTED_CINNAMON_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);

        // Lemon
        generator.registerSimpleCubeAll(ModBlocks.LEMON_PLANKS);
        final TextureMap lemonPlanksTexture = TextureMap.all(id("block/lemon_planks"))
            .put(TextureKey.PARTICLE,id("block/lemon_planks"));
        generator.registerLog(ModBlocks.LEMON_LOG)
            .log(ModBlocks.LEMON_LOG)
            .wood(ModBlocks.LEMON_WOOD);
        generator.registerLog(ModBlocks.STRIPPED_LEMON_LOG)
            .log(ModBlocks.STRIPPED_LEMON_LOG)
            .wood(ModBlocks.STRIPPED_LEMON_WOOD);

        final Identifier lemonPressurePlate = Models.PRESSURE_PLATE_UP.upload(ModBlocks.LEMON_PRESSURE_PLATE, lemonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createPressurePlateBlockState(ModBlocks.LEMON_PRESSURE_PLATE,
            lemonPressurePlate,
            Models.PRESSURE_PLATE_DOWN.upload(ModBlocks.LEMON_PRESSURE_PLATE, lemonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.LEMON_PRESSURE_PLATE, lemonPressurePlate);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceBlockState(ModBlocks.LEMON_FENCE,
            Models.FENCE_POST.upload(ModBlocks.LEMON_FENCE, lemonPlanksTexture, generator.modelCollector),
            Models.FENCE_SIDE.upload(ModBlocks.LEMON_FENCE, lemonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.LEMON_FENCE, Models.FENCE_INVENTORY.upload(ModBlocks.LEMON_FENCE, lemonPlanksTexture, generator.modelCollector));

        final Identifier lemonFenceGateModel = Models.TEMPLATE_FENCE_GATE.upload(ModBlocks.LEMON_FENCE_GATE, lemonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceGateBlockState(ModBlocks.LEMON_FENCE_GATE,
            Models.TEMPLATE_FENCE_GATE_OPEN.upload(ModBlocks.LEMON_FENCE_GATE, lemonPlanksTexture, generator.modelCollector),
            lemonFenceGateModel,
            Models.TEMPLATE_FENCE_GATE_WALL_OPEN.upload(ModBlocks.LEMON_FENCE_GATE, lemonPlanksTexture, generator.modelCollector),
            Models.TEMPLATE_FENCE_GATE_WALL.upload(ModBlocks.LEMON_FENCE_GATE, lemonPlanksTexture, generator.modelCollector),
            false
        ));
        generator.registerParentedItemModel(ModBlocks.LEMON_FENCE_GATE, lemonFenceGateModel);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createButtonBlockState(ModBlocks.LEMON_BUTTON,
            Models.BUTTON.upload(ModBlocks.LEMON_BUTTON, lemonPlanksTexture, generator.modelCollector),
            Models.BUTTON_PRESSED.upload(ModBlocks.LEMON_BUTTON, lemonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.LEMON_BUTTON, Models.BUTTON_INVENTORY.upload(ModBlocks.LEMON_BUTTON, lemonPlanksTexture, generator.modelCollector));

        final Identifier lemonStairsModel = Models.STAIRS.upload(ModBlocks.LEMON_STAIRS, lemonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createStairsBlockState(ModBlocks.LEMON_STAIRS,
            Models.INNER_STAIRS.upload(ModBlocks.LEMON_STAIRS, lemonPlanksTexture, generator.modelCollector),
            lemonStairsModel,
            Models.OUTER_STAIRS.upload(ModBlocks.LEMON_STAIRS, lemonPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.LEMON_STAIRS, lemonStairsModel);

        final Identifier lemonSlabModel = Models.SLAB.upload(ModBlocks.LEMON_SLAB, lemonPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSlabBlockState(ModBlocks.LEMON_SLAB,
            lemonSlabModel,
            Models.SLAB_TOP.upload(ModBlocks.LEMON_SLAB, lemonPlanksTexture, generator.modelCollector),
            id("block/lemon_planks")
        ));
        generator.registerParentedItemModel(ModBlocks.LEMON_SLAB, lemonSlabModel);

        generator.registerDoor(ModBlocks.LEMON_DOOR);
        generator.registerOrientableTrapdoor(ModBlocks.LEMON_TRAPDOOR);
        generator.registerSingleton(ModBlocks.LEMON_LEAVES, TexturedModel.LEAVES);

        generator.registerHangingSign(ModBlocks.STRIPPED_LEMON_LOG, ModBlocks.LEMON_HANGING_SIGN, ModBlocks.LEMON_WALL_HANGING_SIGN);

        Identifier lemonSignModel = Models.PARTICLE.upload(ModBlocks.LEMON_SIGN, TextureMap.particle(ModBlocks.LEMON_PLANKS), generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.LEMON_SIGN, lemonSignModel));
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.LEMON_WALL_SIGN, lemonSignModel));
        generator.registerItemModel(ModBlocks.LEMON_SIGN.asItem());
        generator.excludeFromSimpleItemModelGeneration(ModBlocks.LEMON_WALL_SIGN);

        generator.registerFlowerPotPlant(ModBlocks.LEMON_SAPLING, ModBlocks.POTTED_LEMON_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);

        // Frostbark
        generator.registerSimpleCubeAll(ModBlocks.FROSTBARK_PLANKS);
        final TextureMap frostbarkPlanksTexture = TextureMap.all(id("block/frostbark_planks"))
            .put(TextureKey.PARTICLE,id("block/frostbark_planks"));
        generator.registerLog(ModBlocks.FROSTBARK_LOG)
            .log(ModBlocks.FROSTBARK_LOG)
            .wood(ModBlocks.FROSTBARK_WOOD);
        generator.registerLog(ModBlocks.STRIPPED_FROSTBARK_LOG)
            .log(ModBlocks.STRIPPED_FROSTBARK_LOG)
            .wood(ModBlocks.STRIPPED_FROSTBARK_WOOD);

        final Identifier frostbarkPressurePlate = Models.PRESSURE_PLATE_UP.upload(ModBlocks.FROSTBARK_PRESSURE_PLATE, frostbarkPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createPressurePlateBlockState(ModBlocks.FROSTBARK_PRESSURE_PLATE,
            frostbarkPressurePlate,
            Models.PRESSURE_PLATE_DOWN.upload(ModBlocks.FROSTBARK_PRESSURE_PLATE, frostbarkPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.FROSTBARK_PRESSURE_PLATE, frostbarkPressurePlate);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceBlockState(ModBlocks.FROSTBARK_FENCE,
            Models.FENCE_POST.upload(ModBlocks.FROSTBARK_FENCE, frostbarkPlanksTexture, generator.modelCollector),
            Models.FENCE_SIDE.upload(ModBlocks.FROSTBARK_FENCE, frostbarkPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.FROSTBARK_FENCE, Models.FENCE_INVENTORY.upload(ModBlocks.FROSTBARK_FENCE, frostbarkPlanksTexture, generator.modelCollector));

        final Identifier frostbarkFenceGateModel = Models.TEMPLATE_FENCE_GATE.upload(ModBlocks.FROSTBARK_FENCE_GATE, frostbarkPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceGateBlockState(ModBlocks.FROSTBARK_FENCE_GATE,
            Models.TEMPLATE_FENCE_GATE_OPEN.upload(ModBlocks.FROSTBARK_FENCE_GATE, frostbarkPlanksTexture, generator.modelCollector),
            frostbarkFenceGateModel,
            Models.TEMPLATE_FENCE_GATE_WALL_OPEN.upload(ModBlocks.FROSTBARK_FENCE_GATE, frostbarkPlanksTexture, generator.modelCollector),
            Models.TEMPLATE_FENCE_GATE_WALL.upload(ModBlocks.FROSTBARK_FENCE_GATE, frostbarkPlanksTexture, generator.modelCollector),
            false
        ));
        generator.registerParentedItemModel(ModBlocks.FROSTBARK_FENCE_GATE, frostbarkFenceGateModel);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createButtonBlockState(ModBlocks.FROSTBARK_BUTTON,
            Models.BUTTON.upload(ModBlocks.FROSTBARK_BUTTON, frostbarkPlanksTexture, generator.modelCollector),
            Models.BUTTON_PRESSED.upload(ModBlocks.FROSTBARK_BUTTON, frostbarkPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.FROSTBARK_BUTTON, Models.BUTTON_INVENTORY.upload(ModBlocks.FROSTBARK_BUTTON, frostbarkPlanksTexture, generator.modelCollector));

        final Identifier frostbarkStairsModel = Models.STAIRS.upload(ModBlocks.FROSTBARK_STAIRS, frostbarkPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createStairsBlockState(ModBlocks.FROSTBARK_STAIRS,
            Models.INNER_STAIRS.upload(ModBlocks.FROSTBARK_STAIRS, frostbarkPlanksTexture, generator.modelCollector),
            frostbarkStairsModel,
            Models.OUTER_STAIRS.upload(ModBlocks.FROSTBARK_STAIRS, frostbarkPlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.FROSTBARK_STAIRS, frostbarkStairsModel);

        final Identifier frostbarkSlabModel = Models.SLAB.upload(ModBlocks.FROSTBARK_SLAB, frostbarkPlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSlabBlockState(ModBlocks.FROSTBARK_SLAB,
            frostbarkSlabModel,
            Models.SLAB_TOP.upload(ModBlocks.FROSTBARK_SLAB, frostbarkPlanksTexture, generator.modelCollector),
            id("block/frostbark_planks")
        ));
        generator.registerParentedItemModel(ModBlocks.FROSTBARK_SLAB, frostbarkSlabModel);

        generator.registerDoor(ModBlocks.FROSTBARK_DOOR);
        generator.registerOrientableTrapdoor(ModBlocks.FROSTBARK_TRAPDOOR);
        generator.registerSingleton(ModBlocks.FROSTBARK_LEAVES, TexturedModel.LEAVES);

        generator.registerHangingSign(ModBlocks.STRIPPED_FROSTBARK_LOG, ModBlocks.FROSTBARK_HANGING_SIGN, ModBlocks.FROSTBARK_WALL_HANGING_SIGN);

        Identifier frostbarkSignModel = Models.PARTICLE.upload(ModBlocks.FROSTBARK_SIGN, TextureMap.particle(ModBlocks.FROSTBARK_PLANKS), generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.FROSTBARK_SIGN, frostbarkSignModel));
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.FROSTBARK_WALL_SIGN, frostbarkSignModel));
        generator.registerItemModel(ModBlocks.FROSTBARK_SIGN.asItem());
        generator.excludeFromSimpleItemModelGeneration(ModBlocks.FROSTBARK_WALL_SIGN);

        generator.registerFlowerPotPlant(ModBlocks.FROSTBARK_SAPLING, ModBlocks.POTTED_FROSTBARK_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);

        // Amethine
        generator.registerSimpleCubeAll(ModBlocks.AMETHINE_PLANKS);
        final TextureMap amethinePlanksTexture = TextureMap.all(id("block/amethine_planks"))
            .put(TextureKey.PARTICLE,id("block/amethine_planks"));
        generator.registerLog(ModBlocks.AMETHINE_DENDRITE)
            .log(ModBlocks.AMETHINE_DENDRITE)
            .wood(ModBlocks.AMETHINE_GEODE);
        generator.registerLog(ModBlocks.STRIPPED_AMETHINE_DENDRITE)
            .log(ModBlocks.STRIPPED_AMETHINE_DENDRITE)
            .wood(ModBlocks.STRIPPED_AMETHINE_GEODE);

        final Identifier amethinePressurePlate = Models.PRESSURE_PLATE_UP.upload(ModBlocks.AMETHINE_PRESSURE_PLATE, amethinePlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createPressurePlateBlockState(ModBlocks.AMETHINE_PRESSURE_PLATE,
            amethinePressurePlate,
            Models.PRESSURE_PLATE_DOWN.upload(ModBlocks.AMETHINE_PRESSURE_PLATE, amethinePlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.AMETHINE_PRESSURE_PLATE, amethinePressurePlate);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceBlockState(ModBlocks.AMETHINE_FENCE,
            Models.FENCE_POST.upload(ModBlocks.AMETHINE_FENCE, amethinePlanksTexture, generator.modelCollector),
            Models.FENCE_SIDE.upload(ModBlocks.AMETHINE_FENCE, amethinePlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.AMETHINE_FENCE, Models.FENCE_INVENTORY.upload(ModBlocks.AMETHINE_FENCE, amethinePlanksTexture, generator.modelCollector));

        final Identifier amethineFenceGateModel = Models.TEMPLATE_FENCE_GATE.upload(ModBlocks.AMETHINE_FENCE_GATE, amethinePlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createFenceGateBlockState(ModBlocks.AMETHINE_FENCE_GATE,
            Models.TEMPLATE_FENCE_GATE_OPEN.upload(ModBlocks.AMETHINE_FENCE_GATE, amethinePlanksTexture, generator.modelCollector),
            amethineFenceGateModel,
            Models.TEMPLATE_FENCE_GATE_WALL_OPEN.upload(ModBlocks.AMETHINE_FENCE_GATE, amethinePlanksTexture, generator.modelCollector),
            Models.TEMPLATE_FENCE_GATE_WALL.upload(ModBlocks.AMETHINE_FENCE_GATE, amethinePlanksTexture, generator.modelCollector),
            false
        ));
        generator.registerParentedItemModel(ModBlocks.AMETHINE_FENCE_GATE, amethineFenceGateModel);

        generator.blockStateCollector.accept(BlockStateModelGenerator.createButtonBlockState(ModBlocks.AMETHINE_BUTTON,
            Models.BUTTON.upload(ModBlocks.AMETHINE_BUTTON, amethinePlanksTexture, generator.modelCollector),
            Models.BUTTON_PRESSED.upload(ModBlocks.AMETHINE_BUTTON, amethinePlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.AMETHINE_BUTTON, Models.BUTTON_INVENTORY.upload(ModBlocks.AMETHINE_BUTTON, amethinePlanksTexture, generator.modelCollector));

        final Identifier amethineStairsModel = Models.STAIRS.upload(ModBlocks.AMETHINE_STAIRS, amethinePlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createStairsBlockState(ModBlocks.AMETHINE_STAIRS,
            Models.INNER_STAIRS.upload(ModBlocks.AMETHINE_STAIRS, amethinePlanksTexture, generator.modelCollector),
            amethineStairsModel,
            Models.OUTER_STAIRS.upload(ModBlocks.AMETHINE_STAIRS, amethinePlanksTexture, generator.modelCollector)
        ));
        generator.registerParentedItemModel(ModBlocks.AMETHINE_STAIRS, amethineStairsModel);

        final Identifier amethineSlabModel = Models.SLAB.upload(ModBlocks.AMETHINE_SLAB, amethinePlanksTexture, generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSlabBlockState(ModBlocks.AMETHINE_SLAB,
            amethineSlabModel,
            Models.SLAB_TOP.upload(ModBlocks.AMETHINE_SLAB, amethinePlanksTexture, generator.modelCollector),
            id("block/amethine_planks")
        ));
        generator.registerParentedItemModel(ModBlocks.AMETHINE_SLAB, amethineSlabModel);

        generator.registerDoor(ModBlocks.AMETHINE_DOOR);
        generator.registerOrientableTrapdoor(ModBlocks.AMETHINE_TRAPDOOR);
        generator.registerSingleton(ModBlocks.AMETHINE_LEAVES, TexturedModel.LEAVES);

        generator.registerHangingSign(ModBlocks.STRIPPED_AMETHINE_DENDRITE, ModBlocks.AMETHINE_HANGING_SIGN, ModBlocks.AMETHINE_WALL_HANGING_SIGN);

        Identifier amethineSignModel = Models.PARTICLE.upload(ModBlocks.AMETHINE_SIGN, TextureMap.particle(ModBlocks.AMETHINE_PLANKS), generator.modelCollector);
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.AMETHINE_SIGN, amethineSignModel));
        generator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(ModBlocks.AMETHINE_WALL_SIGN, amethineSignModel));
        generator.registerItemModel(ModBlocks.AMETHINE_SIGN.asItem());
        generator.excludeFromSimpleItemModelGeneration(ModBlocks.AMETHINE_WALL_SIGN);

        generator.registerFlowerPotPlant(ModBlocks.AMETHINE_SAPLING, ModBlocks.POTTED_AMETHINE_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);
    }
}