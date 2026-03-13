package com.fresco;

public class SelfFinance extends Student {
    @Override
    public String result(String MarksOfStudent) {
        String[] sections = MarksOfStudent.split("\\|");
        String[] subjects = sections[0].split(",");

        double totalGradePoints = 0;
        double totalCredits = 0;

        for (String subject : subjects) {
            String[] details = subject.split(" ");
            if (details.length < 2) continue; // Prevent errors
            double marks = Double.parseDouble(details[0]);
            double credits = Double.parseDouble(details[1]);
            totalGradePoints += getGradePoint(marks) * credits;
            totalCredits += credits;
        }

        if (sections.length > 1) { // Ensure sports section exists
            String[] sports = sections[1].split(",");
            if (sports.length == 3 && Integer.parseInt(sports[0]) == 1) {
                double sportsMarks = Double.parseDouble(sports[1]);
                double sportsCredits = Double.parseDouble(sports[2]);
                totalGradePoints += getGradePoint(sportsMarks) * sportsCredits;
                totalCredits += sportsCredits;
            }
        }

        // Prevent division by zero
        if (totalCredits == 0) return "0.00";

        double cgpa = totalGradePoints / totalCredits;
        return String.format("%.2f", cgpa); // Ensure correct format
    }
}
