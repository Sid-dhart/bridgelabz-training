package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Evaluates floating-point arithmetic expressions to demonstrate operator precedence.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = input.nextDouble();

        System.out.print("Enter b: ");
        double b = input.nextDouble();

        System.out.print("Enter c: ");
        double c = input.nextDouble();

        double op1 = a + b * c;
        double op2 = a * b + c;
        double op3 = c + a / b;
        double op4 = a % b + c;

        System.out.println(
            "The results of Double Operations are " +
            op1 + ", " + op2 + ", " + op3 + ", and " + op4
        );

        input.close();
    }
}
