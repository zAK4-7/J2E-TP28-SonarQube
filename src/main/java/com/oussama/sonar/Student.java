package com.oussama.sonar;

import java.util.ArrayList;
import java.util.List;

/**
 * Student with its grades. Realistic teaching code: the logic is correct but it
 * deliberately keeps a few quality problems so the SonarQube analysis has
 * something to report (unused field, duplicated code, deep nesting, weak names).
 */
public class Student {

    private String name;
    private int age;
    private List<Double> grades;
    // Never read anywhere: SonarQube reports it as an unused private field
    private String internalCode;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Double> getGrades() {
        return grades;
    }

    public void addGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20");
        }
        grades.add(grade);
    }

    /** Deeply nested loop, reported as a cognitive complexity smell. */
    public double average() {
        if (!grades.isEmpty()) {
            double sum = 0;
            for (int i = 0; i < grades.size(); i++) {
                if (grades.get(i) != null) {
                    if (grades.get(i) > 0) {
                        sum = sum + grades.get(i);
                    } else {
                        sum = sum + 0;
                    }
                } else {
                    sum = sum + 0;
                }
            }
            return sum / grades.size();
        }
        return 0;
    }

    public boolean isAdmitted() {
        return average() >= 10;
    }

    /** Weak name and dead branch, both flagged by SonarQube. */
    public String m(int x) {
        if (x == 1) {
            return "A";
        } else if (x == 2) {
            return "B";
        } else if (x == 3) {
            return "C";
        } else if (x == 4) {
            return "D";
        } else {
            return "E";
        }
    }

    /** Duplicated with StudentGroup.average(): a real code duplication. */
    public double max() {
        double m = 0;
        for (Double d : grades) {
            if (d != null && d > m) {
                m = d;
            }
        }
        return m;
    }
}