package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes sum of n natural numbers using a for loop and compares with formula.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class NaturalSumForCompare {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        if (n > 0) {
            // Compute using for loop
            int loopSum = 0;
            for (int i = 1; i <= n; i++) {
                loopSum += i;
            }

            // Compute using formula
            int formulaSum = n * (n + 1) / 2;

            System.out.println("For loop sum: " + loopSum);
            System.out.println("Formula sum: " + formulaSum);
            System.out.println("Results match: " + (loopSum == formulaSum));
        } else {
            System.out.println("The number " + n + " is not a natural number");
        }

        input.close();
    }
}
