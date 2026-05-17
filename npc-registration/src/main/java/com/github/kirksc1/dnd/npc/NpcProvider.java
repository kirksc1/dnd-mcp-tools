package com.github.kirksc1.dnd.npc;

import java.util.Optional;

/**
 * Looks up NPC definitions by optional scope and normalized name.
 */
public interface NpcProvider {

    Optional<Npc> NO_NPC = Optional.empty();

    /**
     * Looks up an NPC by scope and name.
     *
     * @param scope the scope to search
     * @param name the NPC name to search for
     * @return the matching NPC, or an empty optional when none is found
     */
    Optional<Npc> get(String scope, String name);
}
