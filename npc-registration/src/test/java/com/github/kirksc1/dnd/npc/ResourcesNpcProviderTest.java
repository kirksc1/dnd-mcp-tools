package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import com.github.kirksc1.dnd.PathBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.DescriptiveResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ResourcesNpcProviderTest {

    @Test
    void constructorRejectsNullDependencies() {
        ResourceLoader resourceLoader = new MapResourceLoader(Map.of());
        PathBuilder pathBuilder = (scope, name) -> "npc.yml";
        YAMLMapper objectMapper = new YAMLMapper();

        assertThrows(IllegalArgumentException.class, () -> new ResourcesNpcProvider(null, pathBuilder, objectMapper));
        assertThrows(IllegalArgumentException.class, () -> new ResourcesNpcProvider(resourceLoader, null, objectMapper));
        assertThrows(IllegalArgumentException.class, () -> new ResourcesNpcProvider(resourceLoader, pathBuilder, null));
    }

    @Test
    void getRejectsNullOrBlankName() {
        ResourcesNpcProvider provider = new ResourcesNpcProvider(
                new MapResourceLoader(Map.of()),
                (scope, name) -> "npc.yml",
                new YAMLMapper()
        );

        assertThrows(IllegalArgumentException.class, () -> provider.get("scope", null));
        assertThrows(IllegalArgumentException.class, () -> provider.get("scope", " "));
    }

    @Test
    void getReturnsEmptyWhenResourceDoesNotExist() {
        ResourcesNpcProvider provider = new ResourcesNpcProvider(
                new MapResourceLoader(Map.of()),
                (scope, name) -> scope + "/" + name + ".yml",
                new YAMLMapper()
        );

        Optional<Npc> npc = provider.get("default", "Goblin Warrior");

        assertTrue(npc.isEmpty());
    }

    @Test
    void getLoadsNpcFromResolvedResource() {
        MapResourceLoader resourceLoader = new MapResourceLoader(Map.of(
                "default/Goblin Warrior.yml", yamlResource("""
                        name: Goblin Warrior
                        description: A quick skirmisher.
                        basic_information:
                          type: Small humanoid
                          alignment: Chaotic neutral
                          challenge_rating: 1/4 (50 XP)
                        combat_statistics:
                          armor_class: 15 (leather armor, shield)
                          hit_points: 7 (2d6)
                          initiative: +2 (12)
                          speed: 30 ft.
                        ability_scores:
                          STR: 8 (-1)
                          DEX: 14 (+2)
                          CON: 10 (+0)
                          INT: 10 (+0)
                          WIS: 8 (-1)
                          CHA: 8 (-1)
                        skills:
                          - Stealth +6
                        senses:
                          - Darkvision 60 ft.
                        languages:
                          - Common
                          - Goblin
                        traits:
                          - name: Nimble Escape
                            description: The goblin can hide as a bonus action.
                        actions:
                          - name: Scimitar
                            description: Melee Weapon Attack.
                        """)
        ));
        ResourcesNpcProvider provider = new ResourcesNpcProvider(
                resourceLoader,
                (scope, name) -> scope + "/" + name + ".yml",
                new YAMLMapper()
        );

        Optional<Npc> npc = provider.get("default", "Goblin Warrior");

        assertTrue(npc.isPresent());
        assertEquals("Goblin Warrior", npc.get().getName());
        assertEquals("A quick skirmisher.", npc.get().getDescription());
        assertEquals("Small humanoid", npc.get().getBasicInformation().getType());
        assertEquals("1/4 (50 XP)", npc.get().getBasicInformation().getChallengeRating());
        assertEquals("15 (leather armor, shield)", npc.get().getCombatStatistics().getArmorClass());
        assertEquals("14 (+2)", npc.get().getAbilityScores().getDex());
        assertEquals("Stealth +6", npc.get().getSkills().getFirst());
        assertEquals("Goblin", npc.get().getLanguages().get(1));
        assertEquals("Nimble Escape", npc.get().getTraits().getFirst().getName());
        assertEquals("Scimitar", npc.get().getActions().getFirst().getName());
    }

    @Test
    void getReturnsEmptyWhenResourceCannotBeParsed() {
        ResourcesNpcProvider provider = new ResourcesNpcProvider(
                new MapResourceLoader(Map.of("default/Broken.yml", yamlResource("name: ["))),
                (scope, name) -> scope + "/" + name + ".yml",
                new YAMLMapper()
        );

        Optional<Npc> npc = provider.get("default", "Broken");

        assertFalse(npc.isPresent());
    }

    private static Resource yamlResource(String yaml) {
        return new ByteArrayResource(yaml.getBytes(StandardCharsets.UTF_8));
    }

    private static class MapResourceLoader implements ResourceLoader {

        private final Map<String, Resource> resources = new HashMap<>();

        private MapResourceLoader(Map<String, Resource> resources) {
            this.resources.putAll(resources);
        }

        @Override
        public Resource getResource(String location) {
            return resources.getOrDefault(location, new DescriptiveResource(location));
        }

        @Override
        public ClassLoader getClassLoader() {
            return getClass().getClassLoader();
        }
    }
}
