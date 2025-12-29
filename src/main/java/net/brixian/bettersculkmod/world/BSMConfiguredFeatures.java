package net.brixian.bettersculkmod.world;

import net.brixian.bettersculkmod.BSMBlocks;
import net.brixian.bettersculkmod.BetterSculkMod;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

import java.util.List;

public class BSMConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> GLOWSHROOM_GIANT = registerKey("glowshroom_giant");
    public static final RegistryKey<ConfiguredFeature<?, ?>> GLOWSHROOM_PATCH = registerKey("glowshroom_patch");


    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        register(context, GLOWSHROOM_GIANT, Feature.HUGE_BROWN_MUSHROOM, new HugeMushroomFeatureConfig(
                BlockStateProvider.of(BSMBlocks.GLOWSHROOM_BLOCK),
                BlockStateProvider.of(BSMBlocks.GLOWSHROOM_STEM),
                3
        ));

        register(context, GLOWSHROOM_PATCH, Feature.RANDOM_PATCH,
                ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK,
                        new SimpleBlockFeatureConfig(BlockStateProvider.of(BSMBlocks.GLOWSHROOM.getDefaultState())),
               List.of(Blocks.SCULK)));

    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(BetterSculkMod.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}