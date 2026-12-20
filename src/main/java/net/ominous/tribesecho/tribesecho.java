package net.ominous.tribesecho;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.ominous.tribesecho.items.ModItems;
import net.ominous.tribesecho.loot.MobLootModifiers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class tribesecho implements ModInitializer {
	public static final String MOD_ID = "tribesecho";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();


		LootTableEvents.MODIFY.register(MobLootModifiers::modifylootTables);



	}
}