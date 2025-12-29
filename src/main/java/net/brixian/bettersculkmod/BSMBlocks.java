package net.brixian.bettersculkmod;

import net.brixian.bettersculkmod.block.GlowshroomBlock;
import net.brixian.bettersculkmod.block.SculkJawBlock;
import net.brixian.bettersculkmod.world.BSMConfiguredFeatures;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BSMBlocks {
    public static final Block GLOWSHROOM = registerBlock("glowshroom",
            new GlowshroomBlock(BSMConfiguredFeatures.GLOWSHROOM_GIANT, AbstractBlock.Settings.copy(Blocks.RED_MUSHROOM), Blocks.SCULK));
    public static final Block GLOWSHROOM_BLOCK = registerBlock("glowshroom_block",
            new MushroomBlock(AbstractBlock.Settings.copy(Blocks.RED_MUSHROOM_BLOCK).luminance((state) -> 10)));
    public static final Block GLOWSHROOM_STEM = registerBlock("glowshroom_stem",
            new MushroomBlock(AbstractBlock.Settings.copy(GLOWSHROOM_BLOCK)));
    public static final Block DECAYED_BONE_BLOCK = registerBlock("decayed_bone_block",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.BONE_BLOCK)));
    public static final Block SCULK_JAW = registerBlock("sculk_jaw",
    new SculkJawBlock(AbstractBlock.Settings.copy(Blocks.SCULK).noCollision()));
    public static final Block DRIED_SCULK = registerBlock("dried_sculk",
            new Block(AbstractBlock.Settings.copy(Blocks.SCULK)));
    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(BetterSculkMod.MOD_ID, name), block);
    }
    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(BetterSculkMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerBSMBlocks() {
        BetterSculkMod.LOGGER.info("Registering Mod Blocks for " + BetterSculkMod.MOD_ID);
    }
}
