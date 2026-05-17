package com.github.kirksc1.dnd.mcp.npc;

import com.github.kirksc1.dnd.SimpleIdentifierNormalizer;
import com.github.kirksc1.dnd.npc.Npc;
import com.github.kirksc1.dnd.npc.NpcProvider;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NpcRegistryTest {

    @Test
    void constructorRejectsNullProviderList() {
        assertThrows(IllegalArgumentException.class, () -> new NpcRegistry(null, new SimpleIdentifierNormalizer()));
    }

    @Test
    void getNpcNormalizesScopeAndNameBeforeQueryingProviders() {
        RecordingProvider provider = new RecordingProvider(Optional.empty());
        NpcRegistry registry = new NpcRegistry(List.of(provider), new SimpleIdentifierNormalizer());

        registry.getNpc("Test Module", "Goblin Warrior");

        assertEquals(List.of("test-module", NpcRegistry.DEFAULT_SCOPE), provider.scopes);
        assertEquals(List.of("goblin-warrior", "goblin-warrior"), provider.names);
    }

    @Test
    void getNpcReturnsNpcFromMatchingRequestedScope() {
        Npc expectedNpc = npc("Scoped NPC");
        NpcRegistry registry = new NpcRegistry(
                List.of((scope, name) -> "test-module".equals(scope) ? Optional.of(expectedNpc) : Optional.empty()),
                new SimpleIdentifierNormalizer()
        );

        assertSame(expectedNpc, registry.getNpc("Test Module", "Scoped NPC"));
    }

    @Test
    void getNpcFallsBackToDefaultScopeWhenRequestedScopeDoesNotFindNpc() {
        Npc expectedNpc = npc("Default NPC");
        NpcRegistry registry = new NpcRegistry(
                List.of((scope, name) -> NpcRegistry.DEFAULT_SCOPE.equals(scope) ? Optional.of(expectedNpc) : Optional.empty()),
                new SimpleIdentifierNormalizer()
        );

        assertSame(expectedNpc, registry.getNpc("Missing Scope", "Default NPC"));
    }

    @Test
    void getNpcReturnsNullWhenNoProviderFindsNpc() {
        NpcRegistry registry = new NpcRegistry(
                List.of((scope, name) -> Optional.empty()),
                new SimpleIdentifierNormalizer()
        );

        assertNull(registry.getNpc("Missing Scope", "Missing NPC"));
    }

    @Test
    void getNpcStopsSearchingProvidersAfterNpcIsFound() {
        Npc expectedNpc = npc("First NPC");
        RecordingProvider firstProvider = new RecordingProvider(Optional.of(expectedNpc));
        RecordingProvider secondProvider = new RecordingProvider(Optional.of(npc("Second NPC")));
        NpcRegistry registry = new NpcRegistry(List.of(firstProvider, secondProvider), new SimpleIdentifierNormalizer());

        assertSame(expectedNpc, registry.getNpc("Test Module", "First NPC"));
        assertEquals(1, firstProvider.names.size());
        assertEquals(0, secondProvider.names.size());
    }

    private static Npc npc(String name) {
        Npc npc = new Npc();
        npc.setName(name);
        return npc;
    }

    private static class RecordingProvider implements NpcProvider {

        private final Optional<Npc> response;
        private final List<String> scopes = new ArrayList<>();
        private final List<String> names = new ArrayList<>();

        private RecordingProvider(Optional<Npc> response) {
            this.response = response;
        }

        @Override
        public Optional<Npc> get(String scope, String name) {
            scopes.add(scope);
            names.add(name);
            return response;
        }
    }
}
