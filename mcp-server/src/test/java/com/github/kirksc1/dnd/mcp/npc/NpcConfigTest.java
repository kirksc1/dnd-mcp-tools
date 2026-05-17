package com.github.kirksc1.dnd.mcp.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.kirksc1.dnd.IdentifierNormalizer;
import com.github.kirksc1.dnd.SimpleIdentifierNormalizer;
import com.github.kirksc1.dnd.npc.Npc;
import com.github.kirksc1.dnd.npc.NpcProvider;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.DefaultResourceLoader;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class NpcConfigTest {

    private final NpcConfig config = new NpcConfig();

    @Test
    void getIdentifierNormalizerReturnsSimpleIdentifierNormalizer() {
        IdentifierNormalizer normalizer = config.getIdentifierNormalizer();

        assertInstanceOf(SimpleIdentifierNormalizer.class, normalizer);
    }

    @Test
    void getNpcAutoRegistrationCreatesRegistrationProcessor() {
        NpcDynamicFilesystemRegistration registration = NpcConfig.getNpcAutoRegistration(
                new SimpleIdentifierNormalizer(),
                new DefaultResourceLoader(),
                new ObjectMapper()
        );

        assertNotNull(registration);
    }

    @Test
    void getNpcRegistryUsesProvidedNpcProviders() {
        Npc expectedNpc = new Npc();
        expectedNpc.setName("Provided NPC");
        NpcProvider provider = (scope, name) -> Optional.of(expectedNpc);

        NpcRegistry registry = config.getNpcRegistry(Optional.of(List.of(provider)), new SimpleIdentifierNormalizer());

        assertSame(expectedNpc, registry.getNpc("Any Scope", "Any Name"));
    }

    @Test
    void getNpcRegistryUsesEmptyProviderListWhenProvidersAreAbsent() {
        NpcRegistry registry = config.getNpcRegistry(Optional.empty(), new SimpleIdentifierNormalizer());

        assertNull(registry.getNpc("Any Scope", "Any Name"));
    }
}
