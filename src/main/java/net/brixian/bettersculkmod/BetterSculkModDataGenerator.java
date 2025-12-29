package net.brixian.bettersculkmod;

import net.brixian.bettersculkmod.datagen.*;
import net.brixian.bettersculkmod.other.BSMTrimMaterial;
import net.brixian.bettersculkmod.world.BSMConfiguredFeatures;
import net.brixian.bettersculkmod.world.BSMPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class BetterSculkModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack =fabricDataGenerator.createPack();
		pack.addProvider(BSMRegisteryProvider::new);
		pack.addProvider(BSMLootTableProvider::new);
		pack.addProvider(BSMModelProvider::new);
		pack.addProvider(BSMRecipeProvider::new);
		pack.addProvider(BSMBlockTagsProvider::new);
		pack.addProvider(BSMLanguageProvider::new);

	}
	@Override
	public void buildRegistry(RegistryBuilder registryBuilder) {
		registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, BSMConfiguredFeatures::bootstrap);
		registryBuilder.addRegistry(RegistryKeys.PLACED_FEATURE, BSMPlacedFeatures::bootstrap);
		registryBuilder.addRegistry(RegistryKeys.TRIM_MATERIAL, BSMTrimMaterial::bootstrap);
	}
}
