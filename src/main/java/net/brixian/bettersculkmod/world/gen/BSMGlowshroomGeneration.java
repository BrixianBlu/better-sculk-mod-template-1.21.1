package net.brixian.bettersculkmod.world.gen;

import net.brixian.bettersculkmod.world.BSMPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public class BSMGlowshroomGeneration {
    public static void generateGlowshrooms() {
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DEEP_DARK),
                GenerationStep.Feature.VEGETAL_DECORATION, BSMPlacedFeatures.GLOWSHROOM_PATCH_PLACED);
    }
}
