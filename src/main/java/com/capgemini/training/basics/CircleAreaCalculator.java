package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Calculates the area of a circle given its radius.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class CircleAreaCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        double area = Math.PI * radius * radius;
        System.out.println("Area of circle: " + area);

        input.close();
    }
}
