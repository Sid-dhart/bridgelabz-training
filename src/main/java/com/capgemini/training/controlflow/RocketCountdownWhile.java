package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Counts down from user input to 1 using a while loop.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read starting counter
        System.out.print("Enter countdown start: ");
        int counter = input.nextInt();

        // Countdown loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}
