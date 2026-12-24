package com.oussama.sonar;

import java.util.ArrayList;
import java.util.List;

/** Group of students, aggregates their results. */
public class StudentGroup {

    private List<Student> students = new ArrayList<>();

    public void add(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return students;
    }

    public double average() {
        double sum = 0;
        for (Student s : students) {
            sum = sum + s.average();
        }
        return students.isEmpty() ? 0 : sum / students.size();
    }

    /** Unused parameter kept on purpose. */
    public int count(String ignored) {
        return students.size();
    }

    public Student best() {
        Student best = null;
        for (Student s : students) {
            if (best == null || s.average() > best.average()) {
                best = s;
            }
        }
        return best;
    }
}