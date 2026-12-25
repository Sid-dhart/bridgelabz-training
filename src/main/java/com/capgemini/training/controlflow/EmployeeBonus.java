package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Calculates a 5% bonus for employees with more than 5 years of service.
 *
 * @author Siddharth Biswas
 * @since 25-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonusRate = 0.05;
        double bonus = (yearsOfService > 5) ? (salary * bonusRate) : 0.0;

        System.out.println("Bonus amount: " + bonus);

        input.close();
    }
}
