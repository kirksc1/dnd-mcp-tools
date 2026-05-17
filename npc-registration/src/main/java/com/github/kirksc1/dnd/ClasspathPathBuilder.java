package com.github.kirksc1.dnd;

/**
 * Builds classpath resource locations for scoped NPC YAML documents.
 */
public class ClasspathPathBuilder extends AbstractPathBuilder {

    /**
     * Creates a classpath path builder.
     *
     * @param normalizer the normalizer used for scope and name segments
     */
    public ClasspathPathBuilder(IdentifierNormalizer normalizer) {
        super(normalizer);
    }

    /**
     * Builds a classpath location for a scoped NPC YAML document.
     *
     * @param scope the NPC scope
     * @param name the NPC name
     * @return a classpath resource location ending in {@code .yml}
     */
    public String buildPath(String scope, String name) {
        StringBuilder buffer = new StringBuilder();
        buffer.append("classpath:");
        buffer.append(normalizePathSegment(scope));
        buffer.append("/");
        buffer.append(normalizePathSegment(name));
        buffer.append(".yml");

        return buffer.toString();
    }
}
