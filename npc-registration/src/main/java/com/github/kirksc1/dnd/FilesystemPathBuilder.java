package com.github.kirksc1.dnd;

import java.io.File;

/**
 * Builds file resource locations for scoped NPC YAML documents on the filesystem.
 */
public class FilesystemPathBuilder extends AbstractPathBuilder {

    private static final String PATH_DELIMITER = "/";

    private final String pathRoot;

    /**
     * Creates a filesystem path builder with no root prefix.
     *
     * @param normalizer the normalizer used for scope and name segments
     */
    public FilesystemPathBuilder(IdentifierNormalizer normalizer) {
        super(normalizer);
        this.pathRoot = "";
    }

    /**
     * Creates a filesystem path builder with an optional root prefix.
     *
     * @param normalizer the normalizer used for scope and name segments
     * @param pathRoot the filesystem root to prepend to generated paths
     */
    public FilesystemPathBuilder(IdentifierNormalizer normalizer, String pathRoot) {
        super(normalizer);

        if (pathRoot != null) {
            String tempRoot = pathRoot;
            tempRoot = tempRoot.replace("\\", PATH_DELIMITER);
            if ( !tempRoot.endsWith(PATH_DELIMITER) ) {
                tempRoot= tempRoot + PATH_DELIMITER;
            }
            this.pathRoot = tempRoot;
        } else {
            this.pathRoot = "";
        }
    }

    /**
     * Builds a file location for a scoped NPC YAML document.
     *
     * @param scope the NPC scope
     * @param name the NPC name
     * @return a file resource location ending in {@code .yml}
     */
    public String buildPath(String scope, String name) {
        StringBuilder buffer = new StringBuilder();
        buffer.append("file:");
        buffer.append(pathRoot);
        buffer.append(normalizePathSegment(scope));
        buffer.append(PATH_DELIMITER);
        buffer.append(normalizePathSegment(name));
        buffer.append(".yml");

        return buffer.toString();
    }
}
