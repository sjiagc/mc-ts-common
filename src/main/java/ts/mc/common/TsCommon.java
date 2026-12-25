package ts.mc.common;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import ts.mc.common.recipe.TsRecipes;

/**
 * ts_common: shared parts for TS mods. It adds the TS tab to the crafting recipe book and a shaped recipe type,
 * ts:crafting_shaped, whose recipes show in it. A mod puts its recipes there by saving them through
 * {@link ts.mc.common.data.TsRecipeOutput} in its data generator. It also adds the TS advancement tab, whose root
 * is {@link ts.mc.common.advancement.TsAdvancements#ROOT}.
 */
@Mod(TsCommon.MODID)
public class TsCommon {
    public static final String MODID = "ts_common";
    /** Namespace of what this mod registers: the ts:ts category and icon item, and ts:crafting_shaped. */
    public static final String NAMESPACE = "ts";

    public TsCommon(IEventBus modEventBus) {
        TsRecipes.ITEMS.register(modEventBus);
        TsRecipes.RECIPE_SERIALIZERS.register(modEventBus);
        TsRecipes.RECIPE_BOOK_CATEGORIES.register(modEventBus);
    }
}
