package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Reads fee and discount percentage from user input and calculates final fee.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class FeeDiscountInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter fee (INR): ");
        double fee = input.nextDouble();

        System.out.print("Enter discount percent: ");
        double discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / 100;
        double finalFee = fee - discount;

        System.out.println(
            "The discount amount is INR " + discount +
            " and final discounted fee is INR " + finalFee
        );
        input.close();
    }
}
