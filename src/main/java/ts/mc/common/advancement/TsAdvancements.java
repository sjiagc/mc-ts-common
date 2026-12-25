package ts.mc.common.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.Identifier;
import ts.mc.common.TsCommon;

/**
 * The TS tab of the Advancements screen. Its root, ts:root ({@code data/ts/advancement/root.json}), is titled "TS",
 * has the TS icon, and is earned on a player's first tick in a world, without a toast or chat message, so the tab is
 * always there. A TS mod puts its advancements in the tab by making its top advancement a child of {@link #ROOT}:
 * {@code Advancement.Builder.advancement().parent(TsAdvancements.root()).display(...)}.
 */
public final class TsAdvancements {
    /** ts:root, the root of the TS advancement tab. */
    public static final Identifier ROOT = Identifier.fromNamespaceAndPath(TsCommon.NAMESPACE, "root");

    /**
     * A stand-in for ts:root, to pass to {@code Advancement.Builder.parent(AdvancementHolder)} in a mod's
     * advancement data generator. The builder only uses its ID; the real root is ts_common's root.json. (The
     * builder's {@code parent(Identifier)} is marked for removal.)
     */
    public static AdvancementHolder root() {
        return Advancement.Builder.advancement().build(ROOT);
    }

    private TsAdvancements() {
    }
}
