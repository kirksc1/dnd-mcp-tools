package com.github.kirksc1.dnd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClasspathPathBuilderTest {

    private final ClasspathPathBuilder builder = new ClasspathPathBuilder(new SimpleIdentifierNormalizer());

    @Test
    void buildPathCreatesClasspathResourcePath() {
        assertEquals("classpath:default/goblin-warrior.yml", builder.buildPath("Default", "Goblin Warrior"));
    }

    @Test
    void buildPathNormalizesScopeAndName() {
        ClasspathPathBuilder builder = new ClasspathPathBuilder(identifier -> "normalized-" + identifier);

        assertEquals("classpath:normalized-scope/normalized-name.yml", builder.buildPath("scope", "name"));
    }
}
