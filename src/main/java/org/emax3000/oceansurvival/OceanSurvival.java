package org.emax3000.oceansurvival;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import org.emax3000.oceansurvival.block.ModBlocks;
import org.emax3000.oceansurvival.item.ModItemGroups;
import org.emax3000.oceansurvival.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OceanSurvival implements ModInitializer {
	public static final String MOD_ID = "oceansurvival";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		FuelRegistry.INSTANCE.add(ModItems.STARLIGHT_ASHES, 600);
	}
}