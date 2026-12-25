package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Reads two numbers from the user and prints their sum.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double firstNumber = input.nextDouble();

        System.out.print("Enter second number: ");
        double secondNumber = input.nextDouble();

        double sum = firstNumber + secondNumber;
        System.out.println("Sum: " + sum);
        

        input.close();
    }
}
