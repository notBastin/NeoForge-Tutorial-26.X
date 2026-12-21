package net.bastin.neotutorialmod.datagen;

import net.bastin.neotutorialmod.block.ModBlocks;
import net.bastin.neotutorialmod.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.BAGEL.get(), ModelTemplates.FLAT_ITEM);


        /* Blocks */

        blockModels.createTrivialCube(ModBlocks.BAGEL_BLOCK.get());

    }
}
