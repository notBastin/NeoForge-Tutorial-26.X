package net.bastin.neotutorialmod.datagen;

import net.bastin.neotutorialmod.NeoTutorialMod;
import net.bastin.neotutorialmod.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.BAGEL_BLOCK.key());


        /*
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.BAGEL_BLOCK.key());
         */
    }
}
