package net.ominous.tutorialmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.ominous.tutorialmod.items.ModItems;
import net.ominous.tutorialmod.loot.MobLootModifiers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TutorialMod implements ModInitializer {
	public static final String MOD_ID = "tutorialmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();


		LootTableEvents.MODIFY.register(MobLootModifiers::modifylootTables);



	}
}