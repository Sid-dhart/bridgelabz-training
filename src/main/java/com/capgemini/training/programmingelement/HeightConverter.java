package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts height from centimeters into feet and inches.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        double cmPerInch = 2.54;
        double inchesPerFoot = 12.0;

        double totalInches = heightCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches % inchesPerFoot;

        System.out.println(
            "Your Height in cm is " + heightCm +
            " while in feet is " + feet +
            " and inches is " + inches
        );
        input.close();
    }
}
