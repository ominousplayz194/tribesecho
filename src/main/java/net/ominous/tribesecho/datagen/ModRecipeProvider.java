package net.ominous.tribesecho.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.ominous.tribesecho.items.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                List<ItemLike> Craftables = List.of(ModItems.GirthTotem, ModItems.FlightFeather, ModItems.CoalFlower);
                        shaped(RecipeCategory.TOOLS, ModItems.GirthTotem)
                                .pattern("ROR")
                                .pattern(" H ")
                                .define('R', Items.GOLD_INGOT)
                                .define('H', Items.GOLD_BLOCK)
                                .define('O', ModItems.GirthEmerald)
                                .unlockedBy(getHasName(ModItems.GirthEmerald), has(ModItems.GirthEmerald))
                                .save(output);
                        shaped(RecipeCategory.MISC, ModItems.FlightFeather)
                                .pattern("RRR")
                                .pattern("RHR")
                                .pattern("RRR")
                                .define('R', ModItems.SkyFeather)
                                .define('H', Items.ELYTRA)
                                .unlockedBy(getHasName(ModItems.SkyFeather), has(ModItems.SkyFeather))
                                .save(output);
                        shaped(RecipeCategory.MISC, ModItems.CoalFlower)
                                .pattern("RHR")
                                .pattern(" G ")
                                .define('R', Items.COAL)
                                .define('H', Items.WITHER_ROSE)
                                .define('G', Items.SOUL_SAND)
                                .unlockedBy(getHasName(Items.WITHER_ROSE), has(Items.WITHER_ROSE))
                                .save(output);
                        shaped(RecipeCategory.MISC, ModItems.SkyFeather)
                                .pattern("RRR")
                                .pattern("RJR")
                                .pattern("RRR")
                                .define('R', Items.FEATHER)
                                .define('J', Items.WIND_CHARGE)
                                .unlockedBy(getHasName(Items.WIND_CHARGE), has(Items.WIND_CHARGE))
                                .save(output);




            }
        };
    }
}
