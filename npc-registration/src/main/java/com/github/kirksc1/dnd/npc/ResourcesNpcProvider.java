package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.kirksc1.dnd.PathBuilder;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.util.Assert;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

/**
 * Loads NPC definitions from Spring resources and deserializes them with Jackson.
 */
public class ResourcesNpcProvider implements NpcProvider {
    private final ResourceLoader resourceLoader;
    private final PathBuilder pathBuilder;
    private final ObjectMapper objectMapper;

    /**
     * Creates a provider that loads NPC definitions from Spring resources.
     *
     * @param resourceLoader the resource loader used to resolve generated paths
     * @param pathBuilder the path builder used to generate resource locations
     * @param objectMapper the object mapper used to deserialize NPC YAML
     */
    public ResourcesNpcProvider(ResourceLoader resourceLoader, PathBuilder pathBuilder, ObjectMapper objectMapper) {
        Assert.notNull(resourceLoader, "The ResourceLoader provided is null");
        Assert.notNull(pathBuilder, "The PathBuilder provided is null");
        Assert.notNull(objectMapper, "The ObjectMapper provided is null");

        this.resourceLoader = resourceLoader;
        this.pathBuilder = pathBuilder;
        this.objectMapper = objectMapper;
    }

    /**
     * Loads an NPC resource for the supplied scope and name.  If not present with the
     * provided scope, the default DnD scope is used.
     *
     * @param scope the scope to search
     * @param name the NPC name to search for
     * @return the loaded NPC, or an empty optional when the resource is missing or unreadable
     */
    @Override
    public Optional<Npc> get(String scope, String name) {
        Assert.notNull(name, "The name provided is null");
        Assert.hasText(name, "The name provided does not contain text");

        Optional<Npc> retVal = NO_NPC;
        Resource resource = resourceLoader.getResource(pathBuilder.buildPath(scope, name));

        if (resource.exists()) {
            try (Reader reader = new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)) {
                retVal = Optional.ofNullable(objectMapper.readValue(reader, Npc.class));
            } catch (IOException e) {
                //TODO log it
            }
        }

        return retVal;
    }

}
