package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks for a natural number and computes the sum of n natural numbers.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class NaturalNumberSum {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read input number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if positive integer (natural number)
        if (number > 0) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
