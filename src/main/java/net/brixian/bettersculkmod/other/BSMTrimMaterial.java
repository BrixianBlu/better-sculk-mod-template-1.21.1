package net.brixian.bettersculkmod.other;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.trim.ArmorTrimMaterial;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.Map;

public class BSMTrimMaterial {
    public static final RegistryKey<ArmorTrimMaterial> ECHO_SHARD = RegistryKey.of(RegistryKeys.TRIM_MATERIAL,
            Identifier.of(BetterSculkMod.MOD_ID, "echo_shard"));

    public static void bootstrap(Registerable<ArmorTrimMaterial> registerable) {
        register(registerable, ECHO_SHARD, Registries.ITEM.getEntry(Items.ECHO_SHARD),
                Style.EMPTY.withColor(TextColor.parse("#0a5060").getOrThrow()), 0.3f);
    }


    private static void register(Registerable<ArmorTrimMaterial> registerable, RegistryKey<ArmorTrimMaterial> armorTrimKey,
                                 RegistryEntry<Item> item, Style style, float itemModelIndex) {
        ArmorTrimMaterial trimMaterial = new ArmorTrimMaterial(armorTrimKey.getValue().getPath(), item, itemModelIndex, Map.of(),
                Text.translatable(Util.createTranslationKey("trim_material", armorTrimKey.getValue())).fillStyle(style));

        registerable.register(armorTrimKey, trimMaterial);
    }
}