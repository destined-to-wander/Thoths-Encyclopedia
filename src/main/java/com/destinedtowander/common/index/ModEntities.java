package com.destinedtowander.common.index;

import com.destinedtowander.common.entities.BolaEntity;
import com.destinedtowander.common.entities.CatatheioneEntity;
import com.destinedtowander.common.entities.PlayerChargeEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import static com.destinedtowander.ThothsEncyclopedia.id;

public class ModEntities {
    public static final EntityType<PlayerChargeEntity> PLAYER_CHARGE = registerEntity("player_charge",
        EntityType.Builder.create((EntityType.EntityFactory<PlayerChargeEntity>)PlayerChargeEntity::new, SpawnGroup.MISC)
            .makeFireImmune().setDimensions(0.98f, 0.98f).maxTrackingRange(10).trackingTickInterval(10)
    );

    public static final EntityType<BolaEntity> BOLA = registerEntity("bola",
        EntityType.Builder.create((EntityType.EntityFactory<BolaEntity>)BolaEntity::new, SpawnGroup.MISC)
            .makeFireImmune().setDimensions(1.5f, 0.25f).maxTrackingRange(4).trackingTickInterval(20)
    );

    public static final EntityType<CatatheioneEntity> CATATHEIONE = registerEntity("catatheione",
        EntityType.Builder.create((EntityType.EntityFactory<CatatheioneEntity>)CatatheioneEntity::new, SpawnGroup.MISC)
            .makeFireImmune().setDimensions(1.5f, 0.25f).maxTrackingRange(4).trackingTickInterval(20)
    );

    private static <T extends Entity> EntityType<T> registerEntity(String id, EntityType.Builder<T> type) {
        return Registry.register(Registries.ENTITY_TYPE, id(id), type.build(id));
    }
}
