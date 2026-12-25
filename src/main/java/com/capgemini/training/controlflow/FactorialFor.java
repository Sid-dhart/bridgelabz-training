package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes factorial of a natural number using a for loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class FactorialFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number > 0) {
            long factorial = 1L;

            // Multiply numbers from 1 to number
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
