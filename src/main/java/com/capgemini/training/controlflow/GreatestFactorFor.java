package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number beside itself using a for loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class GreatestFactorFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize greatestFactor to 1
        int greatestFactor = 1;

        // Loop backwards from number - 1 down to 1
        for (int i = number - 1; i >= 1; i--) {
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        // Print result
        System.out.println("Greatest factor of " + number + " (beside itself) is " + greatestFactor);

        input.close();
    }
}
