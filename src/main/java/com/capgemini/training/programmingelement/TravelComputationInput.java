package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes total distance in miles and total time in minutes from user inputs.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter from city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter to city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (miles): ");
        double distanceFromToViaMiles = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (miles): ");
        double distanceViaToFinalCityMiles = input.nextDouble();

        System.out.print("Enter time for leg 1 (hours): ");
        int hoursLeg1 = input.nextInt();
        System.out.print("Enter time for leg 1 (minutes): ");
        int minutesLeg1 = input.nextInt();

        System.out.print("Enter time for leg 2 (hours): ");
        int hoursLeg2 = input.nextInt();
        System.out.print("Enter time for leg 2 (minutes): ");
        int minutesLeg2 = input.nextInt();

        double totalDistanceMiles = distanceFromToViaMiles + distanceViaToFinalCityMiles;
        int totalTimeMinutes = (hoursLeg1 * 60 + minutesLeg1) + (hoursLeg2 * 60 + minutesLeg2);

        System.out.println(
            "The Total Distance travelled by " + name + " from " +
            fromCity + " to " + toCity + " via " + viaCity +
            " is " + totalDistanceMiles + " miles and " +
            "the Total Time taken is " + totalTimeMinutes + " minutes"
        );

        input.close();
    }
}
