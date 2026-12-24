package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Finds the side length of a square given its perimeter.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class SquareSideCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter: ");
        double perimeter = input.nextDouble();
        double side = perimeter / 4.0;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
