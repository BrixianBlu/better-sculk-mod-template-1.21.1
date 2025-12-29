package net.brixian.bettersculkmod.entity.client.Souldragger;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.entity.custom.SouldraggerEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class SouldraggerRenderer extends MobEntityRenderer<SouldraggerEntity, SouldraggerModel<SouldraggerEntity>> {
    public SouldraggerRenderer(EntityRendererFactory.Context context) {
        super(context, new SouldraggerModel<>(context.getPart(SouldraggerModel.SOULDRAGGER)), 0.25f);
        this.addFeature(new SouldraggerEyesRenderer<>(this));
    }

    @Override
    public Identifier getTexture(SouldraggerEntity entity) {
        return Identifier.of(BetterSculkMod.MOD_ID, "textures/entity/souldragger/souldragger.png");
    }
}
