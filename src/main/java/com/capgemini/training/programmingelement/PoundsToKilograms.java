package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms (1 pound = 2.2 kg).
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightPounds = input.nextDouble();

        double kgPerPound = 2.2;
        double weightKg = weightPounds * kgPerPound;

        System.out.println(
            "The weight of the person in pound is " + weightPounds +
            " and in kg is " + weightKg
        );

        input.close();
    }
}
