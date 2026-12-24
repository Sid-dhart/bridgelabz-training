package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes the area of a triangle in square inches and square centimeters.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class TriangleAreaCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base (inches): ");
        double baseInches = input.nextDouble();

        System.out.print("Enter height (inches): ");
        double heightInches = input.nextDouble();

        double cmPerInch = 2.54;
        double areaSqInches = 0.5 * baseInches * heightInches;
        double areaSqCm = areaSqInches * cmPerInch * cmPerInch;

        System.out.println(
            "Area of triangle is " + areaSqInches + " sq in and " + areaSqCm + " sq cm"
        );
        input.close();
    }
}
