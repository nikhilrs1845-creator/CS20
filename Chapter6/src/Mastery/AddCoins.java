package Mastery;

import java.util.Scanner;

/*
 * Name: Nikhil Stephenson
 * Course: CSE2140 - 2nd Language Programming
 * Assignment: Add Coins
 *
 * Description:
 * This program asks the user for the number of quarters, dimes,
 * nickels, and pennies they have, then calculates their total value.
 */

public class AddCoins {

    /*
     * Calculates the total value of the coins in cents
     * and returns the formatted dollar amount as a String.
     */
    public static String getDollarAmount(int pennies, int nickels, int dimes, int quarters) {

        // Convert each coin into cents and calculate the total.
        int totalCents = (pennies * 1)
                       + (nickels * 5)
                       + (dimes * 10)
                       + (quarters * 25);

        // Convert cents to dollars and format to two decimal places.
        return String.format("$%.2f", totalCents / 100.0);
    }

    /*
     * Main method collects the number of each coin,
     * calls getDollarAmount(), and displays the total.
     */
    public static void main(String[] args) {

        // Create a Scanner object for user input.
        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter your total coins:");

        // Get the number of each type of coin.
        System.out.print("Quarters: ");
        int quarters = userInput.nextInt();

        System.out.print("Dimes: ");
        int dimes = userInput.nextInt();

        System.out.print("Nickels: ");
        int nickels = userInput.nextInt();

        System.out.print("Pennies: ");
        int pennies = userInput.nextInt();

        // Calculate and display the total dollar amount.
        String total = getDollarAmount(pennies, nickels, dimes, quarters);

        System.out.println();
        System.out.println("Total: " + total);

        // Close the Scanner when the program ends.
        userInput.close();
    }
}

/*
 * SCREEN DUMP:
 *
 * Test Case 1:
 *
 * Enter your total coins:
 * Quarters: 4
 * Dimes: 5
 * Nickels: 10
 * Pennies: 20
 *
 * Total: $2.20
 *
 *
 * Test Case 2:
 *
 * Enter your total coins:
 * Quarters: 8
 * Dimes: 3
 * Nickels: 6
 * Pennies: 15
 *
 * Total: $2.75
 *
 */