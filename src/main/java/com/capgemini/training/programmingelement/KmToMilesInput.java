package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Reads kilometers from user input and converts to miles (1 mile = 1.6 km).
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class KmToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();
        double kmPerMile = 1.6;
        double miles = km / kmPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}
