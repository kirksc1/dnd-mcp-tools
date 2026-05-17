package com.github.kirksc1.dnd.mcp.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.kirksc1.dnd.IdentifierNormalizer;
import com.github.kirksc1.dnd.SimpleIdentifierNormalizer;
import com.github.kirksc1.dnd.npc.NpcProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Spring configuration for NPC lookup, normalization, and dynamic provider registration.
 */
@Configuration
public class NpcConfig {

    /**
     * Creates the identifier normalizer used for NPC lookup and path generation.
     *
     * @return a simple identifier normalizer
     */
    @Bean
    IdentifierNormalizer getIdentifierNormalizer() {
        return new SimpleIdentifierNormalizer();
    }

    /**
     * Creates the registry post-processor that discovers filesystem NPC scopes.
     *
     * @param normalizer the normalizer used for generated filesystem paths
     * @param resourceLoader the resource loader used by generated NPC providers
     * @param objectMapper the object mapper used by generated NPC providers
     * @return the dynamic filesystem registration post-processor
     */
    @Bean
    static NpcDynamicFilesystemRegistration getNpcAutoRegistration(IdentifierNormalizer normalizer, ResourceLoader resourceLoader, ObjectMapper objectMapper) {
        return new NpcDynamicFilesystemRegistration(normalizer, resourceLoader, objectMapper);
    }

    /**
     * Creates the NPC registry from all available NPC providers.
     *
     * @param optionalNpcProviders the optional list of registered NPC providers
     * @param normalizer the normalizer used for registry lookups
     * @return the configured NPC registry
     */
    @Bean
    NpcRegistry getNpcRegistry(Optional<List<NpcProvider>> optionalNpcProviders, IdentifierNormalizer normalizer) {
        return new NpcRegistry(optionalNpcProviders.orElse(new ArrayList<>()), normalizer);
    }
}
