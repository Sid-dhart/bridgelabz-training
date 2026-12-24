package com.capgemini.training.programmingelement;

/**
 * Computes Sam's average percentage marks in Physics, Chemistry, and Maths.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class SamAverageMarks {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int subjectCount = 3;

        double averagePercent = (mathsMarks + physicsMarks + chemistryMarks) / (double) subjectCount;
        System.out.println("Sam’s average mark in PCM is " + averagePercent);
    }
}
