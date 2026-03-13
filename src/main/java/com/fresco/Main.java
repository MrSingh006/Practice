package com.fresco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        sc.nextLine(); // Consume newline
        String marks = sc.nextLine();

        Student student;

        if (type.equals("Aided")) {
            student = new Aided();
        } else {
            student = new SelfFinance();
        }

        System.out.println(student.result(marks));
        sc.close();
    }
}