package net.bastin.neotutorialmod.item;

import net.bastin.neotutorialmod.NeoTutorialMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems((NeoTutorialMod.MOD_ID));

    public static final DeferredItem<Item> BAGEL = ITEMS.registerSimpleItem("bagel");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
