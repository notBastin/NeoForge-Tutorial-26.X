package net.bastin.neotutorialmod.creativemodetab;

import net.bastin.neotutorialmod.NeoTutorialMod;
import net.bastin.neotutorialmod.block.ModBlocks;
import net.bastin.neotutorialmod.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoTutorialMod.MOD_ID);

    public static final Supplier<CreativeModeTab> BAGEL_ITEMS_TAB = CREATIVE_MODE_TABS.register("bagel_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BAGEL.get()))
                    .title(Component.translatable("creativetab.neotutorialmod.bagel_items"))
                    //.withTabsBefore(CreativeModeTabs.INGREDIENTS)
                    //.withTabsAfter(Identifier.fromNamespaceAndPath(NeoTutorialMod.MOD_ID, "bagel_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                            output.accept(ModItems.BAGEL);

                    }).build());

    public static final Supplier<CreativeModeTab> BAGEL_BLOCKS_TAB = CREATIVE_MODE_TABS.register("bagel_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.BAGEL_BLOCK.get()))
                    .title(Component.translatable("creativetab.neotutorialmod.bagel_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BAGEL_BLOCK);


                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
