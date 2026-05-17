package com.github.kirksc1.dnd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbstractPathBuilderTest {

    @Test
    void normalizePathSegmentDelegatesToConfiguredNormalizer() {
        TestPathBuilder builder = new TestPathBuilder(identifier -> "normalized-" + identifier);

        assertEquals("normalized-scope", builder.normalize("scope"));
    }

    private static class TestPathBuilder extends AbstractPathBuilder {

        private TestPathBuilder(IdentifierNormalizer normalizer) {
            super(normalizer);
        }

        @Override
        public String buildPath(String scope, String name) {
            return normalizePathSegment(scope) + "/" + normalizePathSegment(name);
        }

        private String normalize(String segment) {
            return normalizePathSegment(segment);
        }
    }
}
