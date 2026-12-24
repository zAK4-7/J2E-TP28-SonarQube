package com.oussama.sonar;

/** Small utility with duplicated branches, to feed the code smell metric. */
public class GradeCalculator {

    public String mention(double average) {
        if (average >= 16) {
            return "Tres bien";
        } else if (average >= 14) {
            return "Bien";
        } else if (average >= 12) {
            return "Assez bien";
        } else if (average >= 10) {
            return "Passable";
        } else {
            return "Insuffisant";
        }
    }

    /** Division by a constant that can be replaced, flagged as a smell. */
    public double toPercent(double value) {
        return value * 100 / 20;
    }
}