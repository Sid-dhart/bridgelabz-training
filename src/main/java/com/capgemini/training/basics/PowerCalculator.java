package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Computes base raised to exponent without loops or conditionals.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class PowerCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base: ");
        double base = input.nextDouble();

        System.out.print("Enter exponent: ");
        double exponent = input.nextDouble();

        double result = Math.pow(base, exponent);
        System.out.println("Result: " + result);

        input.close();
    }
}
