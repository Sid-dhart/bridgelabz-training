package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts temperature from Fahrenheit to Celsius.
 *
 * @author Siddharth Biswas
 * @since 24-12-2026
 */
public class FahrenheitToCelsiusConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - 32.0) * 5.0 / 9.0;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

        input.close();
    }
}

