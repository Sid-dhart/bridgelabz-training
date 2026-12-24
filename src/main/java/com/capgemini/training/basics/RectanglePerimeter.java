package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Calculates the perimeter of a rectangle given length and width.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class RectanglePerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();

        double perimeter = 2.0 * (length + width);
        System.out.println("Perimeter of rectangle: " + perimeter);

        input.close();
    }
}
