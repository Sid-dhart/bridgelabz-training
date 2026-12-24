package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates how many rounds an athlete must run around a triangular park to cover 5 km.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 (meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 (meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 (meters): ");
        double side3 = input.nextDouble();

        double targetDistanceMeters = 5000.0; // 5 km
        double perimeterMeters = side1 + side2 + side3;
        double rounds = targetDistanceMeters / perimeterMeters;

        System.out.println(
            "The total number of rounds the athlete will run is " + rounds + " to complete 5 km"
        );

        input.close();
    }
}
