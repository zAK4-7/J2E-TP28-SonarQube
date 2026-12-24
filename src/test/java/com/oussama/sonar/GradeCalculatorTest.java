package com.oussama.sonar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeCalculatorTest {

    @Test
    void mentionFollowsTheScale() {
        GradeCalculator c = new GradeCalculator();
        assertEquals("Tres bien", c.mention(18));
        assertEquals("Bien", c.mention(15));
        assertEquals("Assez bien", c.mention(13));
        assertEquals("Passable", c.mention(11));
        assertEquals("Insuffisant", c.mention(5));
    }

    @Test
    void toPercentScalesOnTwenty() {
        assertEquals(50.0, new GradeCalculator().toPercent(10));
    }
}