package com.github.kirksc1.dnd.npc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CombatStatisticsTest {

    @Test
    void gettersReturnAssignedValues() {
        CombatStatistics statistics = new CombatStatistics();

        statistics.setArmorClass("18 (plate armor, shield)");
        statistics.setHitPoints("24 (6d6)");
        statistics.setInitiative("+2 (12)");
        statistics.setSpeed("30 ft.");

        assertEquals("18 (plate armor, shield)", statistics.getArmorClass());
        assertEquals("24 (6d6)", statistics.getHitPoints());
        assertEquals("+2 (12)", statistics.getInitiative());
        assertEquals("30 ft.", statistics.getSpeed());
    }
}
