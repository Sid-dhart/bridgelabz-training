package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Calculates the average of three numbers.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class AverageOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.print("Enter third number: ");
        double num3 = input.nextDouble();

        double average = (num1 + num2 + num3) / 3.0;
        System.out.println("Average: " + average);

        input.close();
    }
}
