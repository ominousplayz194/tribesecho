package net.ominous.tutorialmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.ominous.tutorialmod.items.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.FlightFeather, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SkyFeather, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GirthEmerald, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GirthTotem, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CoalFlower, ModelTemplates.FLAT_ITEM);

    }
}
