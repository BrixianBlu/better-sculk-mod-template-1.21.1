package net.brixian.bettersculkmod.entity.client.Cavity;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.entity.client.BSMModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SkeletonEntityModel;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.util.Identifier;


@Environment(EnvType.CLIENT)
public class CavityRenderer<T extends AbstractSkeletonEntity> extends BipedEntityRenderer<T, SkeletonEntityModel<T>> {


    public CavityRenderer(EntityRendererFactory.Context context) {
        this(context, EntityModelLayers.SKELETON, EntityModelLayers.SKELETON_INNER_ARMOR, EntityModelLayers.SKELETON_OUTER_ARMOR);
        this.addFeature(new CavityEyesRenderer<>(this));

    }

    public CavityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer, EntityModelLayer legArmorLayer, EntityModelLayer bodyArmorLayer) {
        this(ctx, legArmorLayer, bodyArmorLayer, new SkeletonEntityModel<>(ctx.getPart(layer)));
    }
    public CavityRenderer(
            EntityRendererFactory.Context context, EntityModelLayer entityModelLayer, EntityModelLayer entityModelLayer2, SkeletonEntityModel<T> skeletonEntityModel
    ) {
        super(context, skeletonEntityModel, 0.5F);
        this.addFeature(
                new ArmorFeatureRenderer<>(
                        this, new SkeletonEntityModel(context.getPart(entityModelLayer)), new SkeletonEntityModel(context.getPart(entityModelLayer2)), context.getModelManager()
                )
        );

    }

    @Override
    public Identifier getTexture(T entity) {
        return Identifier.of(BetterSculkMod.MOD_ID, "textures/entity/cavity/cavity.png");
    }
}