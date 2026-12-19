package net.bastin.neotutorialmod;

import net.bastin.neotutorialmod.datagen.ModModelProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = NeoTutorialMod.MOD_ID,)
public class NeoTutorialModDataGen {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.addProvider(ModModelProvider::new);
    }
}
