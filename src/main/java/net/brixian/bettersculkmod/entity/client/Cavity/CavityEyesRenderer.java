package net.brixian.bettersculkmod.entity.client.Cavity;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.entity.custom.CavityEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.SkeletonEntityModel;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class CavityEyesRenderer<T extends MobEntity & RangedAttackMob, M extends SkeletonEntityModel<T>> extends EyesFeatureRenderer<T, M>{


    public CavityEyesRenderer(FeatureRendererContext<T, M> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public RenderLayer getEyesTexture() {
        return RenderLayer.getEyes(Identifier.of(BetterSculkMod.MOD_ID, "textures/entity/cavity/cavity_eyes.png"));
    }
}
