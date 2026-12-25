package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Computes sum of n natural numbers using a while loop and compares with formula.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class NaturalSumWhileCompare {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        if (n > 0) {
            // Compute using while loop
            int loopSum = 0;
            int current = 1;
            while (current <= n) {
                loopSum += current;
                current++;
            }

            // Compute using formula
            int formulaSum = n * (n + 1) / 2;

            System.out.println("While loop sum: " + loopSum);
            System.out.println("Formula sum: " + formulaSum);
            System.out.println("Results match: " + (loopSum == formulaSum));
        } else {
            System.out.println("The number " + n + " is not a natural number");
        }

        input.close();
    }
}
