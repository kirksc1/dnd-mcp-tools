package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.util.Assert;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class ResourcesNpcProvider implements NpcProvider {
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper;

    public ResourcesNpcProvider(ResourceLoader resourceLoader, ObjectMapper objectMapper) {
        Assert.notNull(resourceLoader, "The ResourceLoader provided is null");
        Assert.notNull(objectMapper, "The ObjectMapper provided is null");

        this.resourceLoader = resourceLoader;
        this.objectMapper = objectMapper;
    }

    @Override
    public Optional<Npc> get(String scope, String name) {
        Assert.notNull(name, "The name provided is null");
        Assert.hasText(name, "The name provided does not contain text");

        Optional<Npc> retVal = NO_NPC;

        String filename = name.toLowerCase().replace(" ","-");
        Resource resource = resourceLoader.getResource("classpath:" + buildFilePath(scope, filename));

        if (resource.exists()) {
            try (Reader reader = new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)) {
                retVal = Optional.ofNullable(objectMapper.readValue(reader, Npc.class));
            } catch (IOException e) {
                //TODO log it
            }
        }

        return retVal;
    }

    private String buildFilePath(String scope, String name) {
        StringBuilder buffer = new StringBuilder();
        buffer.append(scope).append("/");
        buffer.append(name);
        buffer.append(".yml");

        return buffer.toString();
    }
}
