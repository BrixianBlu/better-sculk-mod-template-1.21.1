package net.brixian.bettersculkmod.entity.client.Souldragger;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.entity.custom.SouldraggerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class SouldraggerEyesRenderer<T extends SouldraggerEntity, M extends SouldraggerModel<T>> extends EyesFeatureRenderer<T, M> {
    public SouldraggerEyesRenderer(FeatureRendererContext<T, M> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public RenderLayer getEyesTexture() {
        return RenderLayer.getEyes(Identifier.of(BetterSculkMod.MOD_ID, "textures/entity/souldragger/souldragger_eyes.png"));
    }


}
