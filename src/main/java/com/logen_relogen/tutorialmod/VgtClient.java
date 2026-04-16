package com.logen_relogen.tutorialmod;

import com.logen_relogen.tutorialmod.item.ModItems;
import net.fabricmc.api.ClientModInitializer;

public class VgtClient implements ClientModInitializer {

    /**
     * Runs the mod initializer on the client environment.
     */
    // very important comment
    @Override
    public void onInitializeClient() {
        ModItems.registerModItems();
    }
}
