package me.peakdominance.normalsneaking;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NormalSneaking implements ModInitializer {
	public static final String MOD_ID = "normal-sneaking";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("NormalSneaking loaded!");
	}
}
