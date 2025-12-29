package net.brixian.bettersculkmod.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.MushroomPlantBlock;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.gen.feature.ConfiguredFeature;

public class GlowshroomBlock extends MushroomPlantBlock {
    private static Block BlockToPlaceOn;

    public GlowshroomBlock(RegistryKey<ConfiguredFeature<?, ?>> featureKey, Settings settings, Block block) {
        super(featureKey, settings);
        this.BlockToPlaceOn = block;
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(this.BlockToPlaceOn);
    }
}
