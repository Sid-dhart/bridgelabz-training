package com.capgemini.training.programmingelement;

/**
 * Converts a fixed distance of 10.8 kilometers to miles.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class KmToMilesConverter {
    public static void main(String[] args) {
        double kilometers = 10.8;
        double milesPerKm = 1.6;
        double miles = kilometers * milesPerKm;

        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
