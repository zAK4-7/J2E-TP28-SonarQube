package com.oussama.sonar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentTest {

    @Test
    void averageOfEmptyGradesIsZero() {
        assertEquals(0.0, new Student("Ali", 20).average());
    }

    @Test
    void averageIsComputedOnAllGrades() {
        Student s = new Student("Ali", 20);
        s.addGrade(10);
        s.addGrade(15);
        assertEquals(12.5, s.average());
    }

    @Test
    void gradeOutOfRangeIsRejected() {
        Student s = new Student("Ali", 20);
        assertThrows(IllegalArgumentException.class, () -> s.addGrade(25));
        assertThrows(IllegalArgumentException.class, () -> s.addGrade(-1));
    }

    @Test
    void admissionDependsOnTheAverage() {
        Student s = new Student("Ali", 20);
        s.addGrade(12);
        assertTrue(s.isAdmitted());

        Student other = new Student("Sara", 21);
        other.addGrade(8);
        assertFalse(other.isAdmitted());
    }

    @Test
    void maxReturnsTheHighestGrade() {
        Student s = new Student("Ali", 20);
        s.addGrade(9);
        s.addGrade(17);
        assertEquals(17.0, s.max());
    }

    @Test
    void mReturnsALetterForEachRank() {
        Student s = new Student("Ali", 20);
        assertEquals("A", s.m(1));
        assertEquals("E", s.m(99));
    }
}