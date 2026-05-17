package com.github.kirksc1.dnd.npc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BasicInformationTest {

    @Test
    void gettersReturnAssignedValues() {
        BasicInformation information = new BasicInformation();

        information.setType("Small humanoid");
        information.setAlignment("Chaotic neutral");
        information.setChallengeRating("1/4 (50 XP)");

        assertEquals("Small humanoid", information.getType());
        assertEquals("Chaotic neutral", information.getAlignment());
        assertEquals("1/4 (50 XP)", information.getChallengeRating());
    }
}
