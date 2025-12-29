package net.brixian.bettersculkmod.other;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class BSMTags {
    public static class Blocks {

        public static final TagKey<Block> SCULK_ENTIES_SPAWNABLE_ON = createTag("sculk_entities_spawnable_on");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(BetterSculkMod.MOD_ID, name));
        }
    }
}
