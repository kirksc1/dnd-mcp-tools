package com.github.kirksc1.dnd.npc;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NpcTest {

    @Test
    void listsDefaultToEmptyMutableLists() {
        Npc npc = new Npc();

        assertNotNull(npc.getSkills());
        assertNotNull(npc.getSenses());
        assertNotNull(npc.getLanguages());
        assertNotNull(npc.getTraits());
        assertNotNull(npc.getActions());
        assertTrue(npc.getSkills().isEmpty());
        assertTrue(npc.getSenses().isEmpty());
        assertTrue(npc.getLanguages().isEmpty());
        assertTrue(npc.getTraits().isEmpty());
        assertTrue(npc.getActions().isEmpty());

        npc.getSkills().add("Stealth +6");

        assertEquals(List.of("Stealth +6"), npc.getSkills());
    }

    @Test
    void gettersReturnAssignedValues() {
        Npc npc = new Npc();
        BasicInformation basicInformation = new BasicInformation();
        CombatStatistics combatStatistics = new CombatStatistics();
        AbilityScores abilityScores = new AbilityScores();
        NamedDescription trait = new NamedDescription();
        NamedDescription action = new NamedDescription();

        npc.setName("Goblin Warrior");
        npc.setDescription("A quick skirmisher.");
        npc.setBasicInformation(basicInformation);
        npc.setCombatStatistics(combatStatistics);
        npc.setAbilityScores(abilityScores);
        npc.setSkills(List.of("Stealth +6"));
        npc.setSenses(List.of("Darkvision 60 ft."));
        npc.setLanguages(List.of("Common", "Goblin"));
        npc.setTraits(List.of(trait));
        npc.setActions(List.of(action));

        assertEquals("Goblin Warrior", npc.getName());
        assertEquals("A quick skirmisher.", npc.getDescription());
        assertEquals(basicInformation, npc.getBasicInformation());
        assertEquals(combatStatistics, npc.getCombatStatistics());
        assertEquals(abilityScores, npc.getAbilityScores());
        assertEquals(List.of("Stealth +6"), npc.getSkills());
        assertEquals(List.of("Darkvision 60 ft."), npc.getSenses());
        assertEquals(List.of("Common", "Goblin"), npc.getLanguages());
        assertEquals(List.of(trait), npc.getTraits());
        assertEquals(List.of(action), npc.getActions());
    }
}
