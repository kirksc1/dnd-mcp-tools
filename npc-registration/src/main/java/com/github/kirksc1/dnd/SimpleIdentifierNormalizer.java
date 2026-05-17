package com.github.kirksc1.dnd;

/**
 * Normalizes identifiers by lowercasing them and replacing spaces with hyphens.
 */
public class SimpleIdentifierNormalizer implements IdentifierNormalizer {

    /**
     * Normalizes an identifier by lowercasing it and replacing spaces with hyphens.
     *
     * @param identifier the identifier to normalize
     * @return the normalized identifier, or {@code null} when the input is {@code null}
     */
    @Override
    public String normalize(String identifier) {
        if (identifier == null) {
            return identifier;
        }

        identifier = identifier.replaceAll("\\p{Punct}&&[^-]", "");
        identifier = identifier.toLowerCase().replace(" ","-");

        return identifier;
    }
}
