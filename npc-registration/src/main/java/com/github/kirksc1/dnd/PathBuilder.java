package com.github.kirksc1.dnd;

/**
 * Builds a resource location for an NPC document from a scope and NPC name.
 */
public interface PathBuilder {

    /**
     * Builds a resource location for the supplied scope and NPC name.
     *
     * @param scope the NPC scope or catalog namespace
     * @param name the NPC name
     * @return the resource location for the NPC document
     */
    String buildPath(String scope, String name);

}
