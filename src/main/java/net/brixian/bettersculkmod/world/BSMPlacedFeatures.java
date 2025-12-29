package net.brixian.bettersculkmod.world;

import net.brixian.bettersculkmod.BSMBlocks;
import net.brixian.bettersculkmod.BetterSculkMod;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;

import java.util.List;

public class BSMPlacedFeatures {
    public static final RegistryKey<PlacedFeature> GLOWSHROOM_PLACED = registerKey("glowshroom_placed");
    public static final RegistryKey<PlacedFeature> GLOWSHROOM_PATCH_PLACED = registerKey("glowshroom_patch_placed");

    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatures = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
        register(context, GLOWSHROOM_PLACED, configuredFeatures.getOrThrow(BSMConfiguredFeatures.GLOWSHROOM_GIANT),
                VegetationPlacedFeatures.treeModifiersWithWouldSurvive(
                        PlacedFeatures.createCountExtraModifier(2, 0.01f, 2), BSMBlocks.GLOWSHROOM));
        register(context, GLOWSHROOM_PATCH_PLACED, configuredFeatures.getOrThrow(BSMConfiguredFeatures.GLOWSHROOM_PATCH),
                RarityFilterPlacementModifier.of(90), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP);
    }


    public static RegistryKey<PlacedFeature> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(BetterSculkMod.MOD_ID, name));
    }

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key,
                                                                                   RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                                                                   PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }
}


