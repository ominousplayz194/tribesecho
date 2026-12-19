package net.ominous.tutorialmod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.ominous.tutorialmod.datagen.ModModelProvider;
import net.ominous.tutorialmod.datagen.ModRecipeProvider;

public class TutorialModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

			pack.addProvider(ModModelProvider::new);
			pack.addProvider(ModRecipeProvider::new);
	}
}
