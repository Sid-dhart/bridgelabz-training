package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Sums floating-point numbers until the user enters 0.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Initialize total and first value
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        // Accumulate until 0
        while (value != 0.0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }

        // Print final total
        System.out.println("Total sum: " + total);

        input.close();
    }
}
