package com.capgemini.training.programmingelement;

/**
 * Calculates Harry's age in 2024 given a birth year of 2000.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class HarryAgeCalculator {
    public static void main(String[] args) {
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println("Harry's age in 2024 is " + age);
    }
}
