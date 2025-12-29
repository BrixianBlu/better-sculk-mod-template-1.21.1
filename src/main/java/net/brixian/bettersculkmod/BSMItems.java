package net.brixian.bettersculkmod;

import net.brixian.bettersculkmod.entity.BSMEntities;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BSMItems {
public static final Item SOULDRAGGER_SPAWN_EGG = registerItem("souldragger_spawn_egg",
        new SpawnEggItem(BSMEntities.SOULDRAGGER, 0xb00b69, 0xff1100, new Item.Settings()));
    public static final Item CAVITY_SPAWN_EGG = registerItem("cavity_spawn_egg",
            new SpawnEggItem(BSMEntities.CAVITY, 0xb00b68, 0xff1110, new Item.Settings()));
    public static final Item INFECTED_SPAWN_EGG = registerItem("infected_spawn_egg",
            new SpawnEggItem(BSMEntities.INFECTED,0xb00b68, 0xff1110, new Item.Settings()));
    public static final Item DECAYED_BONE = registerItem("decayed_bone",
            new Item(new Item.Settings()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(BetterSculkMod.MOD_ID, name), item);
    }

    public static void registedBSMItems() {
    }
}
