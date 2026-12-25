package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Sums numbers until the user enters 0 or a negative number using break.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        // Infinite loop terminated by break
        while (true) {
            System.out.print("Enter a number (<= 0 to stop): ");
            double value = input.nextDouble();

            if (value <= 0.0) {
                break;
            }
            total += value;
        }

        System.out.println("Total sum: " + total);

        input.close();
    }
}
