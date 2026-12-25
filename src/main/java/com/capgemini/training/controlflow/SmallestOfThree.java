package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Checks if the first number is the smallest among three numbers.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class SmallestOfThree {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read three numbers
        System.out.print("Enter number1: ");
        int number1 = input.nextInt();
        System.out.print("Enter number2: ");
        int number2 = input.nextInt();
        System.out.print("Enter number3: ");
        int number3 = input.nextInt();

        // Check if number1 is smallest
        boolean isFirstSmallest = (number1 <= number2 && number1 <= number3);

        // Print result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        input.close();
    }
}
