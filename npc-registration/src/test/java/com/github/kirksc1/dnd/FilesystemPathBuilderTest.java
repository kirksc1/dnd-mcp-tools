package com.github.kirksc1.dnd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FilesystemPathBuilderTest {

    @Test
    void buildPathCreatesRelativeFilePathWhenRootIsOmitted() {
        FilesystemPathBuilder builder = new FilesystemPathBuilder(new SimpleIdentifierNormalizer());

        assertEquals("file:default/goblin-warrior.yml", builder.buildPath("Default", "Goblin Warrior"));
    }

    @Test
    void buildPathPrefixesRootAndAddsTrailingDelimiter() {
        FilesystemPathBuilder builder = new FilesystemPathBuilder(new SimpleIdentifierNormalizer(), "npc-data");

        assertEquals("file:npc-data/default/goblin-warrior.yml", builder.buildPath("Default", "Goblin Warrior"));
    }

    @Test
    void buildPathDoesNotAddDuplicateTrailingDelimiter() {
        FilesystemPathBuilder builder = new FilesystemPathBuilder(new SimpleIdentifierNormalizer(), "npc-data/");

        assertEquals("file:npc-data/default/goblin-warrior.yml", builder.buildPath("Default", "Goblin Warrior"));
    }

    @Test
    void buildPathConvertsWindowsRootDelimiters() {
        FilesystemPathBuilder builder = new FilesystemPathBuilder(new SimpleIdentifierNormalizer(), "C:\\npc-data");

        assertEquals("file:C:/npc-data/default/goblin-warrior.yml", builder.buildPath("Default", "Goblin Warrior"));
    }

    @Test
    void buildPathTreatsNullRootAsEmptyRoot() {
        FilesystemPathBuilder builder = new FilesystemPathBuilder(new SimpleIdentifierNormalizer(), null);

        assertEquals("file:default/goblin-warrior.yml", builder.buildPath("Default", "Goblin Warrior"));
    }
}
