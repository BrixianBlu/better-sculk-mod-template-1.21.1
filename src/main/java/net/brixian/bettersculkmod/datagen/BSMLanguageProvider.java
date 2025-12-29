package net.brixian.bettersculkmod.datagen;

import net.brixian.bettersculkmod.BSMBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class BSMLanguageProvider extends FabricLanguageProvider {
    public BSMLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput,"en_us",registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder translationBuilder) {
      translationBuilder.add(BSMBlocks.SCULK_JAW, "Sculk Jaw");

    }

}
