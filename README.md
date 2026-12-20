# ts-common

A NeoForge library mod for Minecraft 26.3 with parts shared by TS mods (mod ID `ts_common`). Mods that use it, such as Floating Base, need it installed on both the client and the server.

## What it adds

- **The TS tab** in the crafting recipe book (crafting table and inventory), after vanilla's tabs, with a gold "TS" icon. The search tab shows its recipes too.
- **`ts:crafting_shaped`**, a vanilla shaped crafting recipe that shows in the TS tab instead of one of vanilla's tabs. It crafts exactly like a shaped recipe, and the recipe book lays its ingredients out in their shape.
- **`ts:ts`**, the recipe book category behind the tab, and an item of the same ID, named "TS", that's only the tab's icon. It isn't in any creative tab.

## Putting a mod's recipes in the TS tab

In the mod's recipe provider, save recipe builders to a `TsRecipeOutput` instead of the provider's output:

```java
RecipeOutput tsOutput = new TsRecipeOutput(output);
shaped(RecipeCategory.MISC, MyItems.THING.get())
        // ...
        .save(tsOutput, id);
```

Shaped recipes saved through it become `ts:crafting_shaped`. Other recipes pass through unchanged.

## Using it from another mod's build

`./gradlew publish` puts the jar in `../mvn-repo`, a Maven repo next to this project that the TS mods share. In the other mod's `build.gradle` (for a mod that sits in the same folder as this one):

```groovy
repositories {
    maven { url = file('../mvn-repo') }
}

dependencies {
    implementation "ts.mc.common:ts-common:1.0.0-26.3"
}
```

and in its `neoforge.mods.toml`, a required dependency on `ts_common`. After changing ts-common, run `./gradlew publish` here again, then rebuild the other mod.

## How it works

- **Recipe type:** a crafting recipe's tab comes from `recipeBookCategory()`. `TsShapedRecipe` extends `ShapedRecipe` and returns the TS category; its serializer reuses the shaped recipe's codecs. It has to stay a `ShapedRecipe`, because `PlaceRecipeHelper` only lays ingredients out in their shape for that class.
- **The tab:** vanilla's crafting tabs are the constant `CraftingRecipeBookComponent.TABS`. The access transformer (`META-INF/accesstransformer.cfg`) makes it public and non-final, and `TsRecipeBookTab` appends the TS tab on the first `ClientPlayerNetworkEvent.LoggingIn`. It can't happen at client setup: the tab list holds item stacks, which can't be made before item components are bound.
- **Search tab:** `RegisterRecipeBookSearchCategoriesEvent` replaces the crafting search tab's list with vanilla's four categories plus TS.
- **Access transformer:** it also makes `ShapedRecipe.result` public, so `TsShapedRecipe` can copy a shaped recipe.
- **Icon:** `tools/gen_ts_icon.py` draws `assets/ts/textures/item/ts.png`: gold serif letters "TS" with a highlight on top and a dark brown outline. It also writes the mod-list logo `ts_common.png`, the same icon scaled up to 256×256 (`iconFile` in `neoforge.mods.toml`). Run `python tools/gen_ts_icon.py` from the project root after editing `LETTERS`.

## Building

| Command | What it does |
|---|---|
| `./gradlew build` | Builds `build/libs/ts-common-1.0.0-26.3.jar` |
| `./gradlew publish` | Builds it and puts it in `../mvn-repo` for other mods |
| `./gradlew runClient` | Starts a game with only ts-common |
