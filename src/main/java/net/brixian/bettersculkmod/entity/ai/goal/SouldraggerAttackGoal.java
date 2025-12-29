package net.brixian.bettersculkmod.entity.ai.goal;

import net.brixian.bettersculkmod.entity.custom.SouldraggerEntity;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;

public class SouldraggerAttackGoal extends MeleeAttackGoal {
    private SouldraggerEntity souldragger;
    private int ticks;

    public SouldraggerAttackGoal(SouldraggerEntity mob, double speed, boolean pauseWhenMobIdle) {
        super(mob, speed, pauseWhenMobIdle);
        souldragger = ((SouldraggerEntity) mob);
    }
    public void start() {
        super.start();
        this.ticks = 0;
    }

    public void stop() {
        super.stop();
        this.souldragger.setAttacking(false);
    }

    public void tick() {
        super.tick();
        ++this.ticks;
        if (this.ticks >= 5 && this.getCooldown() < this.getMaxCooldown() / 2) {
            this.souldragger.setAttacking(true);
        } else {
            this.souldragger.setAttacking(false);
        }

    }

}
