package com.logen_relogen.tutorialmod;

import com.logen_relogen.tutorialmod.block.ModBlocks;
import com.logen_relogen.tutorialmod.item.ModItemGroups;
import com.logen_relogen.tutorialmod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.item.ItemGroups;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.logen_relogen.tutorialmod.item.ModItems.PINK_GARNET;

public class Vgtmod implements ModInitializer {
	public static final String MOD_ID = "vgtmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

	FuelRegistry.INSTANCE.add(ModItems.STARLIGHT_ASHES, 600);
	}
}