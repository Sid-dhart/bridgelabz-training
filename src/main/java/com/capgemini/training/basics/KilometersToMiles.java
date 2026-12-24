package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Converts distance from kilometers to miles using 0.621371.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();

        double milesPerKm = 0.621371;
        double miles = kilometers * milesPerKm;
        System.out.println("Distance in miles: " + miles);

        input.close();
    }
}
