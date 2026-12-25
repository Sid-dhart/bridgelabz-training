package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Determines whether a number is positive, negative, or zero.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class NumberSignChecker {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check sign
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        input.close();
    }
}
