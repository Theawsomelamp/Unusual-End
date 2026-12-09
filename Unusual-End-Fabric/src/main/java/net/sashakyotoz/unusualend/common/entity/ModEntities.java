package net.sashakyotoz.unusualend.common.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.sashakyotoz.unusualend.UnusualEnd;
import net.sashakyotoz.unusualend.common.entity.custom.*;

public class ModEntities {
    public static final EntityType<WanderingPearlEntity> WANDERING_PEARL = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("wandering_pearl"),
            FabricEntityTypeBuilder.<WanderingPearlEntity>create(SpawnGroup.MISC, WanderingPearlEntity::new).dimensions(EntityDimensions.fixed(0.25F, 0.25F)).build());
    public static final EntityType<PhantomArrowEntity> PHANTOM_ARROW = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("phantom_arrow"),
            FabricEntityTypeBuilder.<PhantomArrowEntity>create(SpawnGroup.MISC, PhantomArrowEntity::new).dimensions(EntityDimensions.fixed(0.5F, 0.5F)).build());
    public static final EntityType<ShinyGrenadeEntity> SHINY_CHARGE = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("bomb_flower"),
            FabricEntityTypeBuilder.<ShinyGrenadeEntity>create(SpawnGroup.MISC, ShinyGrenadeEntity::new).dimensions(EntityDimensions.fixed(0.25F, 0.25F)).build());

    public static final EntityType<EnderblobEntity> ENDER_BLOB = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("ender_blob"),
            FabricEntityTypeBuilder.<EnderblobEntity>create(SpawnGroup.MONSTER, EnderblobEntity::new).dimensions(EntityDimensions.fixed(0.8F, 0.4F)).build());
    public static final EntityType<EnderlingEntity> UNDEAD_ENDERLING = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("undead_enderling"),
            FabricEntityTypeBuilder.<EnderlingEntity>create(SpawnGroup.MONSTER, EnderlingEntity::new).dimensions(EntityDimensions.fixed(0.6F, 1.45F)).build());
    public static final EntityType<EndstoneTrapperEntity> ENDSTONE_TRAPPER = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("endstone_trapper"),
            FabricEntityTypeBuilder.<EndstoneTrapperEntity>create(SpawnGroup.MONSTER, EndstoneTrapperEntity::new).dimensions(EntityDimensions.fixed(0.6F, 1.05F)).build());
    public static final EntityType<FlampyrEntity> ENDER_FIREFLY = Registry.register(Registries.ENTITY_TYPE, UnusualEnd.makeID("ender_firefly"),
            FabricEntityTypeBuilder.<FlampyrEntity>create(SpawnGroup.MONSTER, FlampyrEntity::new).dimensions(EntityDimensions.fixed(0.7f, 0.5f)).build());

    public static void register() {
        FabricDefaultAttributeRegistry.register(ModEntities.ENDER_BLOB, EnderblobEntity.createEnderblobAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.UNDEAD_ENDERLING, EnderlingEntity.createEnderlingAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.ENDER_FIREFLY, FlampyrEntity.createFlampyrAttributes());
    }
}
