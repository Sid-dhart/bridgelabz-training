package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a distance in feet to yards and miles.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class FeetToYardsMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double feetPerYard = 3.0;
        double yardsPerMile = 1760.0;

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println(
            "Distance in feet is " + distanceInFeet +
            ", in yards is " + distanceInYards +
            ", and in miles is " + distanceInMiles
        );
        input.close();
    }
}
