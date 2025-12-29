package net.brixian.bettersculkmod;

import net.brixian.bettersculkmod.entity.BSMEntities;
import net.brixian.bettersculkmod.entity.client.BSMModelLayers;
import net.brixian.bettersculkmod.entity.client.Cavity.CavityRenderer;
import net.brixian.bettersculkmod.entity.client.Infected.InfectedRenderer;
import net.brixian.bettersculkmod.entity.client.Souldragger.SouldraggerModel;
import net.brixian.bettersculkmod.entity.client.Souldragger.SouldraggerRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.SkeletonEntityModel;

public class BetterSculkModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        EntityModelLayerRegistry.registerModelLayer(SouldraggerModel.SOULDRAGGER, SouldraggerModel::getTexturedModelData);
        EntityRendererRegistry.register(BSMEntities.SOULDRAGGER, SouldraggerRenderer::new);
        EntityRendererRegistry.register(BSMEntities.CAVITY, CavityRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(BSMModelLayers.CAVITY, SkeletonEntityModel::getTexturedModelData);
        EntityRendererRegistry.register(BSMEntities.INFECTED, InfectedRenderer::new);

    }
}
