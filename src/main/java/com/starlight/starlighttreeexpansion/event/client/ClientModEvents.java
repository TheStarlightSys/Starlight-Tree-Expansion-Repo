package com.starlight.starlighttreeexpansion.event.client;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.ModBlocks;
import net.minecraft.client.color.block.BlockTintSources;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import java.util.List;

@EventBusSubscriber(modid = StarlightTreeExpansion.MOD_ID, value = Dist.CLIENT)
public class ClientModEvents
{

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerBlockColorHandlers(RegisterColorHandlersEvent.BlockTintSources event) {
        // Parameters are the block's state, the level the block is in, the block's position, and the tint index.
        // The level and position may be null.
        event.register(
                // A list of tint sources to apply to the block. The 'tintindex' defined in
                // the model indexes into the list.
                List.of(
                        BlockTintSources.foliage()
                ),
                // A varargs of blocks to apply the tinting to
                ModBlocks.APPLE_LEAVES.get(), ModBlocks.ORANGE_LEAVES.get()
    );
    }
}
