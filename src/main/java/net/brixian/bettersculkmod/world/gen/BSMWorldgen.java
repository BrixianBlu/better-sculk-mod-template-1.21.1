package net.brixian.bettersculkmod.world.gen;
public class BSMWorldgen {
    public static void generateBSMWorldGen() {
        BSMTreeGeneration.generateTrees();
        BSMEntitySpawns.addSpawns();
        BSMGlowshroomGeneration.generateGlowshrooms();
    }
}
