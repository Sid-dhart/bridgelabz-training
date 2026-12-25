package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes factorial of a positive integer using a while loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class FactorialWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 0) {
            long factorial = 1L;
            int current = 1;

            // Multiply numbers from 1 to number
            while (current <= number) {
                factorial *= current;
                current++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}

