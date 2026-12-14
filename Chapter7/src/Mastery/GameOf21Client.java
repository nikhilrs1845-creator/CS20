package Mastery;

import java.util.Scanner;

/*
 * Name: Nikhil Stephenson
 * Course: CSE 3120 Object-Orientated Programming 1
 * Assignment: Game of 21 Client
 *
 * Description:
 * This program allows the player to play Game of 21 against
 * the computer. Each player receives two cards and can choose
 * to draw a third card. The totals are compared to determine
 * the winner.
 */

public class GameOf21Client {

    public static void main(String[] args) {

        // Create a Scanner and a new GameOf21 object.
        Scanner input = new Scanner(System.in);
        GameOf21 game = new GameOf21();

        // Stores whether the player wants to continue playing.
        String answer = "yes";

        // Continue playing while the player answers yes.
        while (answer.equalsIgnoreCase("yes")) {

            // Deal two cards to the player and computer.
            int playerCard1 = game.dealCard();
            int playerCard2 = game.dealCard();
            int playerCard3 = 0;

            int computerCard1 = game.dealCard();
            int computerCard2 = game.dealCard();

            // Display the game introduction.
            System.out.println("\nWelcome to Game of 21!");

            // Display the player's cards.
            System.out.println("\nYour cards:");
            System.out.println(game.cardName(playerCard1));
            System.out.println(game.cardName(playerCard2));

            // Calculate and display the player's initial total.
            int playerTotal = game.calculateTotal(
                    playerCard1, playerCard2, playerCard3);

            System.out.println("Your total: " + playerTotal);

            // Ask whether the player wants to draw another card.
            System.out.print("\nWould you like another card? (yes/no): ");
            answer = input.nextLine();

            // Deal a third card if the player chooses yes.
            if (answer.equalsIgnoreCase("yes")) {

                playerCard3 = game.dealCard();

                System.out.println("Your third card: "
                        + game.cardName(playerCard3));

                // Recalculate the player's total with the third card.
                playerTotal = game.calculateTotal(
                        playerCard1, playerCard2, playerCard3);

                System.out.println("Your total: " + playerTotal);
            }

            // Display the computer's cards.
            System.out.println("\nComputer's cards:");
            System.out.println(game.cardName(computerCard1));
            System.out.println(game.cardName(computerCard2));

            // Calculate and display the computer's total.
            int computerTotal = game.calculateTotal(
                    computerCard1, computerCard2, 0);

            System.out.println("Computer total: " + computerTotal);

            // Determine and display the winner.
            System.out.println("\n" + game.determineWinner(
                    playerTotal, computerTotal));

            // Ask whether the player wants another round.
            System.out.print("\nPlay another round? (yes/no): ");
            answer = input.nextLine();
        }

        // Display the ending message and close the Scanner.
        System.out.println("Thanks for playing!");
        input.close();
    }
}

/*
SCREEN DUMP

Test Case 1:
Welcome to Game of 21!

Your cards:
Seven
Ten
Your total: 17

Would you like another card? (yes/no): no

Computer's cards:
Six
Eight
Computer total: 14

You win!

Play another round? (yes/no): no
Thanks for playing!


Test Case 2:
Welcome to Game of 21!

Your cards:
Five
Six
Your total: 11

Would you like another card? (yes/no): yes
Your third card: Eight
Your total: 19

Computer's cards:
Nine
Ten
Computer total: 19

It's a tie!

Play another round? (yes/no): no
Thanks for playing!
*/