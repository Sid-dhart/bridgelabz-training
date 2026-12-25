package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all multiples of a number below 100 using a backward for loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read positive integer less than 100
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number > 0 && number < 100) {
            System.out.println("Multiples of " + number + " below 100 are:");
            for (int i = 100; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        input.close();
    }
}
