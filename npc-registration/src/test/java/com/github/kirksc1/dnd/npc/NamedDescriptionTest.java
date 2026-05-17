package com.github.kirksc1.dnd.npc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NamedDescriptionTest {

    @Test
    void gettersReturnAssignedValues() {
        NamedDescription description = new NamedDescription();

        description.setName("Nimble Escape");
        description.setDescription("The NPC can disengage as a bonus action.");

        assertEquals("Nimble Escape", description.getName());
        assertEquals("The NPC can disengage as a bonus action.", description.getDescription());
    }
}
