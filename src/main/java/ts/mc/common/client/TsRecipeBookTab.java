package ts.mc.common.client;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.screens.recipebook.CraftingRecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.SearchRecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeBookCategories;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RegisterRecipeBookSearchCategoriesEvent;
import ts.mc.common.TsCommon;
import ts.mc.common.recipe.TsRecipes;

/**
 * The TS tab of the crafting recipe book (crafting table and inventory), after vanilla's tabs, with the TS icon.
 * The search tab (the compass) shows its recipes too.
 */
@EventBusSubscriber(modid = TsCommon.MODID, value = Dist.CLIENT)
public final class TsRecipeBookTab {

    private TsRecipeBookTab() {
    }

    /**
     * Adds the tab the first time the player joins a world. Vanilla's tab list is a constant; the access transformer
     * makes it replaceable. It can't be done at client setup: the list holds item stacks, which can't be made until
     * items are ready, and the first recipe book screen only opens once the player is in a world.
     */
    @SubscribeEvent
    static void onLoggingIn(ClientPlayerNetworkEvent.LoggingIn event) {
        if (CraftingRecipeBookComponent.TABS.stream().anyMatch(tab -> tab.category() == TsRecipes.TS_CATEGORY.get()))
            return;
        List<RecipeBookComponent.TabInfo> tabs = new ArrayList<>(CraftingRecipeBookComponent.TABS);
        tabs.add(new RecipeBookComponent.TabInfo(TsRecipes.TS_ICON.get(), TsRecipes.TS_CATEGORY.get()));
        CraftingRecipeBookComponent.TABS = List.copyOf(tabs);
    }

    /** The crafting search tab lists only vanilla's categories; this lists vanilla's four plus TS. */
    @SubscribeEvent
    static void onRegisterRecipeBookSearchCategories(RegisterRecipeBookSearchCategoriesEvent event) {
        event.register(SearchRecipeBookCategory.CRAFTING, RecipeBookCategories.CRAFTING_EQUIPMENT,
                RecipeBookCategories.CRAFTING_BUILDING_BLOCKS, RecipeBookCategories.CRAFTING_MISC,
                RecipeBookCategories.CRAFTING_REDSTONE, TsRecipes.TS_CATEGORY.get());
    }
}
