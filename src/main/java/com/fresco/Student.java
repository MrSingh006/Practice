package com.fresco;

public abstract class Student {
    public abstract String result(String MarksOfStudent);

    public double getGradePoint(double marks) {
        if (marks >= 75) return 9.0 + ((marks - 75) / 25);
        if (marks >= 60) return 8.0 + ((marks - 60) / 15);
        if (marks >= 50) return 7.0 + ((marks - 50) / 10);
        if (marks >= 40) return 6.0 + ((marks - 40) / 10);
        return 0.0; // Fail case
    }
}