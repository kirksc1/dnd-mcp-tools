package com.github.kirksc1.dnd.npc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class NpcProviderTest {

    @Test
    void noNpcIsEmptyOptional() {
        assertTrue(NpcProvider.NO_NPC.isEmpty());
    }
}
