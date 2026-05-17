package com.github.kirksc1.dnd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class SimpleIdentifierNormalizerTest {

    private final SimpleIdentifierNormalizer normalizer = new SimpleIdentifierNormalizer();

    @Test
    void normalizeReturnsNullWhenIdentifierIsNull() {
        assertNull(normalizer.normalize(null));
    }

    @Test
    void normalizeConvertsIdentifierToLowercase() {
        assertEquals("goblin-warrior", normalizer.normalize("Goblin Warrior"));
    }

    @Test
    void normalizeReplacesSpacesWithHyphens() {
        assertEquals("goblin-warrior", normalizer.normalize("goblin warrior"));
    }

    @Test
    void normalizePreservesExistingHyphens() {
        assertEquals("goblin-warrior", normalizer.normalize("Goblin-Warrior"));
    }

    @Test
    void normalizePreservesPunctuationOutsideCurrentRegexMatch() {
        assertEquals("mind,-flayer!", normalizer.normalize("Mind, Flayer!"));
    }
}
