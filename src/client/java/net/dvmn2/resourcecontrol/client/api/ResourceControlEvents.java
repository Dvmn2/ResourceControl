package net.dvmn2.resourcecontrol.client.api;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Events of the ResourceControl client mod. Listeners are called on the client thread. A listener that throws
 * is logged and does not stop the other listeners or the mod.
 */
public final class ResourceControlEvents {

    private static final Logger LOGGER = LoggerFactory.getLogger("resourcecontrol");

    /**
     * Fired after a resource reload that changed the pack set has finished successfully.
     */
    public static final Event<PacksApplied> PACKS_APPLIED = EventFactory.createArrayBacked(PacksApplied.class,
            listeners -> packs -> {
                for (PacksApplied listener : listeners) {
                    try {
                        listener.onPacksApplied(packs);
                    } catch (RuntimeException ex) {
                        // A foreign listener must not break the mod.
                        LOGGER.error("A PACKS_APPLIED listener failed", ex);
                    }
                }
            });

    /**
     * Fired when the pack set from the server could not be applied (invalid set, failed download or pack).
     * A refusal by the player is not a failure and does not fire this event.
     */
    public static final Event<SyncFailed> SYNC_FAILED = EventFactory.createArrayBacked(SyncFailed.class,
            listeners -> message -> {
                for (SyncFailed listener : listeners) {
                    try {
                        listener.onSyncFailed(message);
                    } catch (RuntimeException ex) {
                        // A foreign listener must not break the mod.
                        LOGGER.error("A SYNC_FAILED listener failed", ex);
                    }
                }
            });

    /**
     * Fired when the player switches the mod on or off.
     */
    public static final Event<EnabledChanged> ENABLED_CHANGED = EventFactory.createArrayBacked(
            EnabledChanged.class,
            listeners -> enabled -> {
                for (EnabledChanged listener : listeners) {
                    try {
                        listener.onEnabledChanged(enabled);
                    } catch (RuntimeException ex) {
                        // A foreign listener must not break the mod.
                        LOGGER.error("An ENABLED_CHANGED listener failed", ex);
                    }
                }
            });

    private ResourceControlEvents() {
    }

    /**
     * Listener of {@link #PACKS_APPLIED}.
     */
    @FunctionalInterface
    public interface PacksApplied {

        /**
         * @param packs the effective pack set after the reload, immutable
         */
        void onPacksApplied(List<ActivePack> packs);
    }

    /**
     * Listener of {@link #SYNC_FAILED}.
     */
    @FunctionalInterface
    public interface SyncFailed {

        /**
         * @param message short English description of the problem, not meant for display
         */
        void onSyncFailed(String message);
    }

    /**
     * Listener of {@link #ENABLED_CHANGED}.
     */
    @FunctionalInterface
    public interface EnabledChanged {

        /**
         * @param enabled the new state of the mod
         */
        void onEnabledChanged(boolean enabled);
    }
}
