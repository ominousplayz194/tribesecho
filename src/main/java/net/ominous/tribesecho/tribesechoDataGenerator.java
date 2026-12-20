package net.ominous.tribesecho;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.ominous.tribesecho.datagen.ModModelProvider;
import net.ominous.tribesecho.datagen.ModRecipeProvider;

public class tribesechoDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

			pack.addProvider(ModModelProvider::new);
			pack.addProvider(ModRecipeProvider::new);
	}
}
