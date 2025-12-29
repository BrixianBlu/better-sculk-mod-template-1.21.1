package net.brixian.bettersculkmod.world.mushroom;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.world.BSMConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;

import java.util.Optional;

public class MushroomTreeGenerator {
 public static final SaplingGenerator GLOWSHROOM =new SaplingGenerator(BetterSculkMod.MOD_ID + ":glowshroom",
         Optional.empty(), Optional.of(BSMConfiguredFeatures.GLOWSHROOM_GIANT), Optional.empty());
}
