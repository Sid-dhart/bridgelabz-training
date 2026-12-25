package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number beside itself using a while loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize greatestFactor and counter
        int greatestFactor = 1;
        int counter = number - 1;

        // Loop until counter reaches 1
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        // Print result
        System.out.println("Greatest factor of " + number + " (beside itself) is " + greatestFactor);

        input.close();
    }
}
