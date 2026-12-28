package com.starlight.starlighttreeexpansion.datagen;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.worldgen.ModBiomeModifiers;
import com.starlight.starlighttreeexpansion.worldgen.ModFeatures;
import com.starlight.starlighttreeexpansion.worldgen.ModPlacedFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = StarlightTreeExpansion.MOD_ID)
public class ModDatagen {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client pEvent)
    {

        DataGenerator gen = pEvent.getGenerator();
        PackOutput packOut = gen.getPackOutput();

        var provider = pEvent.getReloadableLookupProvider();

        gen.addProvider(true, new ModBlockTagsProvider(packOut, provider));
        gen.addProvider(true, new ModItemTagsProvider(packOut, provider));

        gen.addProvider(true, new ModModelProvider(packOut));


    }
    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent pEvent)
    {
        pEvent.gatherFor(StarlightTreeExpansion.MOD_ID)
                .add(Registries.FEATURE, ModFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap)
                .recipe(ModRecipeProvider::new)
                .lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK));

    }
}
