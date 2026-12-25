package ts.mc.common.recipe;

import com.mojang.serialization.MapCodec;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

/**
 * A vanilla shaped crafting recipe that shows in the recipe book's TS tab ({@link TsRecipes#TS_CATEGORY}) instead of
 * one of vanilla's. It's saved and synced exactly like a shaped recipe, under the serializer ts:crafting_shaped.
 * It extends {@link ShapedRecipe} because the recipe book only places ingredients in their shape for that class.
 */
public class TsShapedRecipe extends ShapedRecipe {
    public static final MapCodec<TsShapedRecipe> MAP_CODEC = ShapedRecipe.MAP_CODEC.xmap(TsShapedRecipe::new, recipe -> recipe);
    public static final StreamCodec<RegistryFriendlyByteBuf, TsShapedRecipe> STREAM_CODEC =
            ShapedRecipe.STREAM_CODEC.map(TsShapedRecipe::new, recipe -> recipe);
    public static final RecipeSerializer<TsShapedRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    /** The same recipe, shown in the TS tab. ({@code result} is opened up by ts_common's access transformer.) */
    public TsShapedRecipe(ShapedRecipe recipe) {
        super(new Recipe.CommonInfo(recipe.showNotification()), new CraftingRecipe.CraftingBookInfo(recipe.category(), recipe.group()),
                recipe.pattern, recipe.result);
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return TsRecipes.TS_CATEGORY.get();
    }

    // ShapedRecipe declares this as RecipeSerializer<ShapedRecipe>; the serializer handles this subclass, and the
    // cast only changes the generic type, which doesn't exist at run time.
    @Override
    @SuppressWarnings("unchecked")
    public RecipeSerializer<ShapedRecipe> getSerializer() {
        return (RecipeSerializer<ShapedRecipe>) (RecipeSerializer<?>) SERIALIZER;
    }
}
