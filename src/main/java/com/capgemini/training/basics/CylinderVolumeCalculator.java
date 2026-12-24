package com.capgemini.training.basics;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder given radius and height.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class CylinderVolumeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        System.out.print("Enter height: ");
        double height = input.nextDouble();

        double volume = Math.PI * radius * radius * height;
        System.out.println("Volume of cylinder: " + volume);

        input.close();
    }
}
