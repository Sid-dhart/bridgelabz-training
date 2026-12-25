package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all factors of a positive integer less than itself using a for loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class FactorsFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check for positive integer
        if (number > 0) {
            System.out.println("Factors of " + number + " are:");
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
