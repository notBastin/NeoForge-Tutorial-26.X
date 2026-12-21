package net.bastin.neotutorialmod;

import net.bastin.neotutorialmod.datagen.ModBlockLootTableProvider;
import net.bastin.neotutorialmod.datagen.ModBlockTagsProvider;
import net.bastin.neotutorialmod.datagen.ModModelProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = NeoTutorialMod.MOD_ID)
public class NeoTutorialModDataGen {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.addProvider(ModModelProvider::new);
        event.addProvider(ModBlockTagsProvider::new);

    }
    /*
    @SubscribeEvent
    public static void gatherClientData(GatherDataRegistryEntriesEvent event) {
        event.lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK));
    }
     */
}
