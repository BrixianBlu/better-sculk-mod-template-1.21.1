package net.brixian.bettersculkmod.world.gen;

import net.brixian.bettersculkmod.entity.BSMEntities;
import net.brixian.bettersculkmod.entity.custom.CavityEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocation;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public class BSMEntitySpawns {
    public static void addSpawns() {
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.DEEP_DARK),
                SpawnGroup.MONSTER, BSMEntities.CAVITY, 30, 1, 2);

        SpawnRestriction.register(BSMEntities.CAVITY, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, CavityEntity::canSpawn);
    }
}
