package net.brixian.bettersculkmod.entity.client.Infected;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class InfectedRenderer extends ZombieEntityRenderer {
    private static final Identifier TEXTURE = Identifier.of(BetterSculkMod.MOD_ID, "textures/entity/infected/infected_eyes.png");

    public InfectedRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(ZombieEntity zombieEntity) {
        return TEXTURE;
    }
}
