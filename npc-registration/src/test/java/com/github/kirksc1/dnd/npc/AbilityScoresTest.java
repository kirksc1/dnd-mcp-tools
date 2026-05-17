package com.github.kirksc1.dnd.npc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbilityScoresTest {

    @Test
    void gettersReturnAssignedValues() {
        AbilityScores scores = new AbilityScores();

        scores.setStr("8 (-1)");
        scores.setDex("15 (+2)");
        scores.setCon("10 (+0)");
        scores.setIntelligence("12 (+1)");
        scores.setWis("14 (+2)");
        scores.setCha("9 (-1)");

        assertEquals("8 (-1)", scores.getStr());
        assertEquals("15 (+2)", scores.getDex());
        assertEquals("10 (+0)", scores.getCon());
        assertEquals("12 (+1)", scores.getIntelligence());
        assertEquals("14 (+2)", scores.getWis());
        assertEquals("9 (-1)", scores.getCha());
    }
}
