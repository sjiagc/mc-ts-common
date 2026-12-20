package ts.mc.common.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import ts.mc.common.TsCommon;

/** The TS recipe book category, the serializer for recipes shown in it, and the tab's icon, all in the ts namespace. */
public final class TsRecipes {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TsCommon.NAMESPACE);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, TsCommon.NAMESPACE);
    public static final DeferredRegister<RecipeBookCategory> RECIPE_BOOK_CATEGORIES =
            DeferredRegister.create(Registries.RECIPE_BOOK_CATEGORY, TsCommon.NAMESPACE);

    /** ts:crafting_shaped: a shaped crafting recipe shown in the TS tab. */
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<TsShapedRecipe>> TS_SHAPED =
            RECIPE_SERIALIZERS.register("crafting_shaped", () -> TsShapedRecipe.SERIALIZER);

    /** ts:ts: the recipe book's TS tab. */
    public static final DeferredHolder<RecipeBookCategory, RecipeBookCategory> TS_CATEGORY =
            RECIPE_BOOK_CATEGORIES.register("ts", RecipeBookCategory::new);

    /** ts:ts, named "TS": only the TS tab's icon (a tab icon has to be an item). Not in any creative tab. */
    public static final DeferredItem<Item> TS_ICON = ITEMS.registerSimpleItem("ts");

    private TsRecipes() {
    }
}
