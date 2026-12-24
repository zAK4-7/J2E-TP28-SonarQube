package com.oussama.sonar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StudentGroupTest {

    @Test
    void emptyGroupAverageIsZero() {
        assertEquals(0.0, new StudentGroup().average());
    }

    @Test
    void groupAverageAggregatesStudents() {
        StudentGroup group = new StudentGroup();
        Student a = new Student("Ali", 20);
        a.addGrade(10);
        Student b = new Student("Sara", 21);
        b.addGrade(14);
        group.add(a);
        group.add(b);

        assertEquals(12.0, group.average());
        assertEquals(2, group.count("ignored"));
        assertEquals("Sara", group.best().getName());
    }

    @Test
    void bestOfEmptyGroupIsNull() {
        assertNull(new StudentGroup().best());
    }
}