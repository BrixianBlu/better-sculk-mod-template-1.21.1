package net.brixian.bettersculkmod.entity;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.entity.custom.CavityEntity;
import net.brixian.bettersculkmod.entity.custom.InfectedEntity;
import net.brixian.bettersculkmod.entity.custom.SouldraggerEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BSMEntities {
    public static final EntityType<SouldraggerEntity> SOULDRAGGER = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(BetterSculkMod.MOD_ID, "souldragger"),
            EntityType.Builder.create(SouldraggerEntity::new, SpawnGroup.MONSTER).dimensions(1f, 1.998f).build());
   public static final EntityType<CavityEntity> CAVITY = Registry.register(Registries.ENTITY_TYPE,
           Identifier.of(BetterSculkMod.MOD_ID, "cavity"),
           EntityType.Builder.create(CavityEntity::new, SpawnGroup.MONSTER).dimensions(1f, 2f).build());
   public static final EntityType<InfectedEntity> INFECTED = Registry.register(Registries.ENTITY_TYPE,
         Identifier.of(BetterSculkMod.MOD_ID, "infected"),
            EntityType.Builder.create(InfectedEntity::new, SpawnGroup.MONSTER).dimensions(0.95f, 1.60f).build());
    public static void registerBSMEntities() {
    }
}

