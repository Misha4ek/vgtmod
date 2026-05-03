package com.logen_relogen.tutorialmod;

import com.logen_relogen.tutorialmod.block.ModBlocks;
import com.logen_relogen.tutorialmod.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.BlockRenderContext;
import net.minecraft.client.render.RenderLayer;

public class VgtClient implements ClientModInitializer {

    /**
     * Runs the mod initializer on the client environment.
     */
    // very important comment
    @Override
    public void onInitializeClient() {
//        ModItems.registerModItems();'
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PINK_GARNET_TRAPDOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PINK_GARNET_DOOR, RenderLayer.getCutout());
    }
}
