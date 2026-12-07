package net.dvmn2.resourcecontrol.client.api;

import net.dvmn2.resourcecontrol.client.ResourceControlConfig;
import net.dvmn2.resourcecontrol.client.state.ActivePacks;

import java.util.List;

/**
 * Implementation of {@link ResourceControlApi}. Client thread only.
 */
final class ResourceControlApiImpl implements ResourceControlApi {

    static final ResourceControlApiImpl INSTANCE = new ResourceControlApiImpl();

    private ResourceControlApiImpl() {
    }

    @Override
    public boolean isEnabled() {
        return ResourceControlConfig.get().enabled;
    }

    @Override
    public boolean isBlockingShaders() {
        return ResourceControlConfig.get().blockShaders;
    }

    @Override
    public List<ActivePack> getActivePacks() {
        return ActivePacks.getEffective().stream()
                .map(entry -> new ActivePack(entry.name(), entry.sha1(), entry.size(), entry.priority(),
                        entry.persistent()))
                .toList();
    }

    @Override
    public int getPersistentCount() {
        return ActivePacks.getPersistentCount();
    }
}
