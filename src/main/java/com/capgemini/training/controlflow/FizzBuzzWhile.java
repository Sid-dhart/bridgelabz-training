package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Prints FizzBuzz sequence from 1 to n using a while loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate positive integer
        if (number > 0) {
            int counter = 1;
            while (counter <= number) {
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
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
