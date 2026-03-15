package net.michael.minesorcery;

import net.fabricmc.api.ModInitializer;

import net.michael.minesorcery.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MineSorcery implements ModInitializer {
	public static final String MOD_ID = "minesorcery";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.registerModItems();
	}
}