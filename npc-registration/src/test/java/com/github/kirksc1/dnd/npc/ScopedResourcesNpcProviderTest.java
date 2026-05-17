package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.DescriptiveResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScopedResourcesNpcProviderTest {

    @Test
    void getDelegatesWhenRequestedScopeMatchesConfiguredScope() {
        ScopedResourcesNpcProvider provider = new ScopedResourcesNpcProvider(
                "default",
                new SingleResourceLoader("default/Goblin.yml", "name: Scoped Goblin"),
                (scope, name) -> scope + "/" + name + ".yml",
                new YAMLMapper()
        );

        assertEquals("Scoped Goblin", provider.get("default", "Goblin").orElseThrow().getName());
    }

    @Test
    void getDelegatesWhenConfiguredScopeAndRequestedScopeAreNull() {
        ScopedResourcesNpcProvider provider = new ScopedResourcesNpcProvider(
                null,
                new SingleResourceLoader("null-scope/Goblin.yml", "name: Null Scope Goblin"),
                (scope, name) -> "null-scope/" + name + ".yml",
                new YAMLMapper()
        );

        assertEquals("Null Scope Goblin", provider.get(null, "Goblin").orElseThrow().getName());
    }

    @Test
    void getReturnsEmptyWhenRequestedScopeDoesNotMatchConfiguredScope() {
        ScopedResourcesNpcProvider provider = new ScopedResourcesNpcProvider(
                "default",
                new SingleResourceLoader("default/Goblin.yml", "name: Scoped Goblin"),
                (scope, name) -> scope + "/" + name + ".yml",
                new YAMLMapper()
        );

        assertTrue(provider.get("other", "Goblin").isEmpty());
    }

    private static class SingleResourceLoader implements ResourceLoader {

        private final String location;
        private final Resource resource;

        private SingleResourceLoader(String location, String yaml) {
            this.location = location;
            this.resource = new ByteArrayResource(yaml.getBytes(StandardCharsets.UTF_8));
        }

        @Override
        public Resource getResource(String location) {
            if (this.location.equals(location)) {
                return resource;
            }
            return new DescriptiveResource(location);
        }

        @Override
        public ClassLoader getClassLoader() {
            return getClass().getClassLoader();
        }
    }
}
