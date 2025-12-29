package net.brixian.bettersculkmod.datagen;

import net.brixian.bettersculkmod.BSMBlocks;
import net.brixian.bettersculkmod.other.BSMTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class BSMBlockTagsProvider extends FabricTagProvider.BlockTagProvider {
    public BSMBlockTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BSMTags.Blocks.SCULK_ENTIES_SPAWNABLE_ON)
                .add(Blocks.SCULK)
                .add(Blocks.SCULK_CATALYST)
                .add(Blocks.DEEPSLATE)
                .add(BSMBlocks.SCULK_JAW)
                .add(BSMBlocks.GLOWSHROOM_BLOCK)
                .add(BSMBlocks.GLOWSHROOM_STEM);

    }
}
