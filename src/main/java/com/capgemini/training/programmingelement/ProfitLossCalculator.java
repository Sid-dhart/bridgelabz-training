package com.capgemini.training.programmingelement;

/**
 * Calculates profit and profit percentage from cost price and selling price.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class ProfitLossCalculator {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        System.out.println(
            "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice + "\n" +
            "The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage
        );
    }
}
