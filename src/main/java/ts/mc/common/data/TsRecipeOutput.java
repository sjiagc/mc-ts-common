package ts.mc.common.data;

import java.util.stream.Stream;

import org.jspecify.annotations.Nullable;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Registry;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.neoforged.neoforge.common.conditions.ICondition;
import ts.mc.common.recipe.TsShapedRecipe;

/**
 * For a mod's recipe provider: passes recipes on to another output, turning shaped recipes into
 * {@link TsShapedRecipe}s, so they show in the recipe book's TS tab. Save a recipe builder to
 * {@code new TsRecipeOutput(output)} instead of {@code output}.
 */
public final class TsRecipeOutput implements RecipeOutput {
    private final RecipeOutput output;

    public TsRecipeOutput(RecipeOutput output) {
        this.output = output;
    }

    @Override
    public void accept(ResourceKey<Recipe<?>> key, Recipe<?> recipe, @Nullable AdvancementHolder advancement, ICondition... conditions) {
        Recipe<?> shown = recipe instanceof ShapedRecipe shaped && !(recipe instanceof TsShapedRecipe) ? new TsShapedRecipe(shaped) : recipe;
        output.accept(key, shown, advancement, conditions);
    }

    @Override
    public Advancement.Builder advancement() {
        return output.advancement();
    }

    @Override
    public <S> HolderGetter<S> lookup(ResourceKey<? extends Registry<? extends S>> key) {
        return output.lookup(key);
    }

    @Override
    @Deprecated
    public <S> Stream<Holder.Reference<S>> listContextElements(ResourceKey<? extends Registry<? extends S>> key) {
        return output.listContextElements(key);
    }
}
