package net.brixian.bettersculkmod;


import net.brixian.bettersculkmod.entity.BSMEntities;
import net.brixian.bettersculkmod.entity.custom.CavityEntity;
import net.brixian.bettersculkmod.entity.custom.InfectedEntity;
import net.brixian.bettersculkmod.entity.custom.SouldraggerEntity;
import net.brixian.bettersculkmod.world.gen.BSMWorldgen;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterSculkMod implements ModInitializer {
	public static final String MOD_ID = "better-sculk-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		BSMEntities.registerBSMEntities();
		BSMItems.registedBSMItems();
		BSMBlocks.registerBSMBlocks();
		BSMWorldgen.generateBSMWorldGen();

		FabricDefaultAttributeRegistry.register(BSMEntities.SOULDRAGGER, SouldraggerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(BSMEntities.CAVITY, CavityEntity.createAbstractSkeletonAttributes());
		FabricDefaultAttributeRegistry.register(BSMEntities.INFECTED, InfectedEntity.createZombieAttributes());

	}
}