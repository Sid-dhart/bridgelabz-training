package com.capgemini.training.programmingelement;

/**
 * Divides pens equally among students and calculates the remainder.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class PenDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int students = 3;
        int pensPerStudent = totalPens / students;
        int remainingPens = totalPens % students;

        System.out.println(
            "The Pen Per Student is " + pensPerStudent +
            " and the remaining pen not distributed is " + remainingPens
        );
    }
}
