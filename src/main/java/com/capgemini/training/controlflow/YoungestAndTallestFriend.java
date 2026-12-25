package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read ages and heights for Amar
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();

        // Read ages and heights for Akbar
        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();

        // Read ages and heights for Anthony
        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();
        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Determine youngest friend
        String youngestFriend = "Amar";
        int minAge = amarAge;

        if (akbarAge < minAge) {
            minAge = akbarAge;
            youngestFriend = "Akbar";
        }
        if (anthonyAge < minAge) {
            minAge = anthonyAge;
            youngestFriend = "Anthony";
        }

        // Determine tallest friend
        String tallestFriend = "Amar";
        double maxHeight = amarHeight;

        if (akbarHeight > maxHeight) {
            maxHeight = akbarHeight;
            tallestFriend = "Akbar";
        }
        if (anthonyHeight > maxHeight) {
            maxHeight = anthonyHeight;
            tallestFriend = "Anthony";
        }

        // Display results
        System.out.println("Youngest friend is " + youngestFriend + " (age " + minAge + ")");
        System.out.println("Tallest friend is " + tallestFriend + " (height " + maxHeight + ")");

        input.close();
    }
}
