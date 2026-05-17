package com.github.kirksc1.dnd;

/**
 * Normalizes user-facing identifiers into stable path or lookup segments.
 */
public interface IdentifierNormalizer {

    /**
     * Normalizes an identifier for use in lookup and path building.
     *
     * @param identifier the identifier to normalize
     * @return the normalized identifier
     */
    String normalize(String identifier);
}
