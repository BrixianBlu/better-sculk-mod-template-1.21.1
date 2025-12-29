package net.brixian.bettersculkmod.block;

import net.brixian.bettersculkmod.entity.BSMEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.SculkBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class SculkJawBlock extends SculkBlock {
    public SculkJawBlock(Settings settings) {
        super(settings);
    }
    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (entity instanceof LivingEntity && entity.getType() != BSMEntities.CAVITY && entity.getType() != BSMEntities.SOULDRAGGER && entity.getType() != BSMEntities.INFECTED) {
            entity.slowMovement(state, new Vec3d(0.8F, 0.75, 0.8F));
                entity.damage(world.getDamageSources().cactus(), 1.0F);
        }
 }}
