package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Prints whether each number from 1 to n is odd or even.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
