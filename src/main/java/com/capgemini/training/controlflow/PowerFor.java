package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes number raised to power using a for loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class PowerFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter the number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Check for positive integers
        if (number > 0 && power >= 0) {
            long result = 1L;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter a positive integer for number and non-negative power.");
        }

        input.close();
    }
}
