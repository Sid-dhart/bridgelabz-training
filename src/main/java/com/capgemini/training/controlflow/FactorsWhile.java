package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds all factors of a positive integer less than itself using a while loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class FactorsWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check for positive integer
        if (number > 0) {
            int counter = 1;
            System.out.println("Factors of " + number + " are:");
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
