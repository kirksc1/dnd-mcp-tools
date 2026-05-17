package com.github.kirksc1.dnd;

/**
 * Base implementation for {@link PathBuilder} types that normalize path segments.
 */
public abstract class AbstractPathBuilder implements PathBuilder {

    private final IdentifierNormalizer normalizer;

    /**
     * Creates a path builder that uses the supplied normalizer for path segments.
     *
     * @param normalizer the normalizer used for scope and name segments
     */
    public AbstractPathBuilder(IdentifierNormalizer normalizer) {
        this.normalizer = normalizer;
    }

    /**
     * Normalizes one path segment.
     *
     * @param segment the segment to normalize
     * @return the normalized segment
     */
    protected String normalizePathSegment(String segment) {
        return normalizer.normalize(segment);
    }
}
