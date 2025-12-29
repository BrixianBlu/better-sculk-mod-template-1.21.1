package net.brixian.bettersculkmod.entity.client.Souldragger;

import net.brixian.bettersculkmod.BetterSculkMod;
import net.brixian.bettersculkmod.entity.custom.SouldraggerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;


public class SouldraggerModel<T extends SouldraggerEntity> extends SinglePartEntityModel<T> {
    public static final EntityModelLayer SOULDRAGGER = new EntityModelLayer(Identifier.of(BetterSculkMod.MOD_ID,"souldragger"), "main");
    private final ModelPart bone;
    private final ModelPart Clawhand;
    public SouldraggerModel(ModelPart root) {
        this.bone = root.getChild("bone");
        this.Clawhand = this.bone.getChild("Clawhand");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData bone = modelPartData.addChild("bone", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 24.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

        ModelPartData clawarm1 = bone.addChild("clawarm1", ModelPartBuilder.create().uv(20, 24).cuboid(-1.0F, -8.0F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -8.0F, 0.0F));

        ModelPartData clawarm2 = bone.addChild("clawarm2", ModelPartBuilder.create().uv(0, 26).cuboid(1.8958F, -5.7237F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(-0.01F)), ModelTransform.pivot(-2.8958F, -18.2763F, 0.0F));

        ModelPartData Clawhand = bone.addChild("Clawhand", ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, -2.0F, -3.0F, 2.0F, 2.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, -24.0F, -1.0F));

        ModelPartData claw1 = Clawhand.addChild("claw1", ModelPartBuilder.create().uv(32, 0).cuboid(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, -7.0F, -2.0F));

        ModelPartData bone3 = Clawhand.addChild("bone3", ModelPartBuilder.create().uv(28, 24).cuboid(-2.0F, -4.0F, 0.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -3.0F, -3.0F));

        ModelPartData claw2 = Clawhand.addChild("claw2", ModelPartBuilder.create().uv(28, 31).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, -9.0F, 4.0F));

        ModelPartData bone2 = Clawhand.addChild("bone2", ModelPartBuilder.create().uv(8, 26).cuboid(-2.0F, -6.0F, 6.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -3.0F, -3.0F));

        ModelPartData Leggroup1 = bone.addChild("Leggroup1", ModelPartBuilder.create().uv(20, 16).cuboid(-4.0F, -2.0F, -7.0F, 2.0F, 2.0F, 6.0F, new Dilation(0.0F))
                .uv(20, 16).cuboid(0.0F, -2.0F, -7.0F, 2.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 0.0F, -3.0F));

        ModelPartData Leggroup2 = bone.addChild("Leggroup2", ModelPartBuilder.create().uv(20, 16).cuboid(-5.0F, -2.0F, -7.0F, 2.0F, 2.0F, 6.0F, new Dilation(0.0F))
                .uv(20, 16).cuboid(-1.0F, -2.0F, -7.0F, 2.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, 0.0F, 11.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }

    @Override
    public void setAngles(SouldraggerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);
        this.setHeadAngles(netHeadYaw, headPitch);

        this.animateMovement(SouldraggerAnimations.IDLE, limbSwing, limbSwingAmount, 2f, 2.5f);
        this.updateAnimation(entity.idleAnimationState, SouldraggerAnimations.WALKING, ageInTicks, 1f);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
        headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

        this.Clawhand.yaw = headYaw * 0.017453292F;
        this.Clawhand.pitch = headPitch * 0.017453292F;
    }
    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        bone.render(matrices, vertexConsumer, light, overlay, color);
    }

    @Override
    public ModelPart getPart() {
        return bone;
    }

}
