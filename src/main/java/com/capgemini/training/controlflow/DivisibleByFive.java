package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks whether an integer is divisible by 5.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5
        boolean isDivisible = (number % 5 == 0);

        // Display result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        input.close();
    }
}
