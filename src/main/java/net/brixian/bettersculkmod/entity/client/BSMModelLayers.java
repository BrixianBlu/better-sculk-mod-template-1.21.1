package net.brixian.bettersculkmod.entity.client;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BSMModelLayers {
    public static final EntityModelLayer CAVITY =
            new EntityModelLayer(Identifier.of(BetterSculkMod.MOD_ID, "cavity"), "main");
    public static final EntityModelLayer SOULDRAGGER =
            new EntityModelLayer(Identifier.of(BetterSculkMod.MOD_ID, "souldragger"), "main");
}
