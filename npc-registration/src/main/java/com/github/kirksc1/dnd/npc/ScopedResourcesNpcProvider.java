package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ResourceLoader;

import java.util.Optional;

public class ScopedResourcesNpcProvider extends ResourcesNpcProvider {

    private final String scope;

    public ScopedResourcesNpcProvider(String scope, ResourceLoader resourceLoader, ObjectMapper objectMapper) {
        super(resourceLoader, objectMapper);

        this.scope = scope;
    }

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
