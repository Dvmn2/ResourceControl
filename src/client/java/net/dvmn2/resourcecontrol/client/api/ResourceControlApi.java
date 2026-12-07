package net.dvmn2.resourcecontrol.client.api;

import java.util.List;

/**
 * Read-only API of the ResourceControl client mod for other mods. Obtain it with:
 * <pre>{@code
 * ResourceControlApi api = ResourceControlApi.get();
 * }</pre>
 * All methods must be called from the client thread. The API cannot change player settings or packs: the
 * emergency switch and the shader block belong to the player (see the {@code /rc} command).
 */
public interface ResourceControlApi {

    /**
     * Returns the API instance.
     */
    static ResourceControlApi get() {
        return ResourceControlApiImpl.INSTANCE;
    }

    /**
     * Whether the mod is switched on. When false it ignores the server and keeps no packs.
     */
    boolean isEnabled();

    /**
     * Whether the player rejects packs with shaders even if the server allows them.
     */
    boolean isBlockingShaders();

    /**
     * Returns the effective pack set from the bottom layer to the top one. The set may differ from what is
     * applied to the resources until the next resource reload finishes (see
     * {@link ResourceControlEvents#PACKS_APPLIED}).
     *
     * @return an immutable list, never null
     */
    List<ActivePack> getActivePacks();

    /**
     * Returns how many packs are saved across restarts.
     */
    int getPersistentCount();
}
