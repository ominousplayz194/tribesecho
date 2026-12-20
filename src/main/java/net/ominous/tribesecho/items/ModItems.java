package net.ominous.tribesecho.items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.ominous.tribesecho.items.custom.GirthTotem;
import net.ominous.tribesecho.tribesecho;
import net.ominous.tribesecho.items.custom.FlightFeather;

import java.util.function.Function;


public class ModItems {
    public static final Item FlightFeather = registerItem("flight_feather", properties -> new FlightFeather(properties.stacksTo(1).durability(1)));
    public static final Item SkyFeather = registerItem("sky_feather", properties -> new Item(properties.stacksTo(16)));
    public static final Item GirthEmerald = registerItem("girth_emerald", Item::new);
    public static final Item GirthTotem = registerItem("girth_totem", properties -> new GirthTotem(properties.stacksTo(1).durability(1)));
    public static final Item CoalFlower = registerItem("coal_flower", properties -> new Item(properties
            .component(DataComponents.COOKING_FUEL,
                    new CookingFuel(new ResolvableInt.Constant(30000), ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)))));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(tribesecho.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(tribesecho.MOD_ID, name)))));
    }

    public static void registerModItems() {
        tribesecho.LOGGER.info("Registering Items for " + tribesecho.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.insertAfter(Items.FEATHER, ModItems.FlightFeather);
            output.insertBefore(Items.FEATHER, ModItems.SkyFeather);
            output.insertAfter(Items.EMERALD, ModItems.GirthEmerald);
             output.insertAfter(Items.COAL, ModItems.CoalFlower);});
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.insertAfter(Items.TOTEM_OF_UNDYING, GirthTotem);
        });
    }
}
