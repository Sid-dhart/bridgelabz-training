package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes number raised to power using a while loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class PowerWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter the number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result and counter
        long result = 1L;
        int counter = 0;

        // Multiply result by number until counter equals power
        while (counter < power) {
            result *= number;
            counter++;
        }

        System.out.println(number + " raised to the power " + power + " is " + result);

        input.close();
    }
}
