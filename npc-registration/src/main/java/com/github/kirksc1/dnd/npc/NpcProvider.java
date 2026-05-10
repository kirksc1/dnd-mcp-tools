package com.github.kirksc1.dnd.npc;

import java.util.Optional;

public interface NpcProvider {

    Optional<Npc> NO_NPC = Optional.empty();

    Optional<Npc> get(String scope, String name);
}
