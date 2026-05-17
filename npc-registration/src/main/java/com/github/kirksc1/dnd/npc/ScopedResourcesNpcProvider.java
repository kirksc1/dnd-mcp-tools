package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.kirksc1.dnd.PathBuilder;
import org.springframework.core.io.ResourceLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Restricts resource-backed NPC lookup to a single configured scope.
 */
public class ScopedResourcesNpcProvider extends ResourcesNpcProvider {

    private final String scope;

    /**
     * Creates a resource-backed provider for a single scope.
     *
     * @param scope the only scope this provider will serve
     * @param resourceLoader the resource loader used to resolve generated paths
     * @param pathBuilder the path builder used to generate resource locations
     * @param objectMapper the object mapper used to deserialize NPC YAML
     */
    public ScopedResourcesNpcProvider(String scope, ResourceLoader resourceLoader, PathBuilder pathBuilder, ObjectMapper objectMapper) {
        super(resourceLoader, pathBuilder, objectMapper);

        this.scope = scope;
    }

    /**
     * Loads an NPC only when the requested scope matches this provider's configured scope.
     *
     * @param scope the requested scope
     * @param name the NPC name to search for
     * @return the loaded NPC, or an empty optional when the scope does not match or no NPC is found
     */
    @Override
    public Optional<Npc> get(String scope, String name) {
        if (
                (this.scope == null && scope == null) ||
                (this.scope != null && this.scope.equals(scope))
        ) {
            return super.get(scope, name);
        }
        return NO_NPC;
    }
}
