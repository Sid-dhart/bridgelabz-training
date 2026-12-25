package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Prints the multiplication table of a given number for multipliers 6 through 9.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print table for 6 to 9
        for (int i = 6; i <= 9; i++) {
            int product = number * i;
            System.out.println(number + " * " + i + " = " + product);
        }

        input.close();
    }
}
