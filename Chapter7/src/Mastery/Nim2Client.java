package Mastery;

import java.util.Scanner;

/*
 * Name: Nikhil Stephenson
 * Course: CSE 3120 Object-Orientated Programming 1
 * Assignment: Nim2
 *
 * Description:
 * This program allows the user to play Nim2 against the
 * computer. Players take turns removing 1 to 3 stones.
 * The game continues until no stones remain.
 */

public class Nim2Client {

    /*
     * Main method controls the game, accepts player input,
     * and switches between the player's and computer's turns.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Nim2 game = new Nim2();

        // Display the welcome message and starting number of stones.
        System.out.println("Welcome to Nim2!");
        System.out.println("\nStarting stones: " + game.getStones());

        // Ask whether the player wants to go first.
        System.out.print("\nWould you like to go first? (yes/no): ");
        boolean playerTurn = input.nextLine().equalsIgnoreCase("yes");

        // Continue playing until the game is over.
        while (!game.isGameOver()) {

            System.out.println("\nStones remaining: " + game.getStones());

            if (playerTurn) {
                // Ask the player how many stones they want to take.
                System.out.print("\nHow many stones would you like to take (1-3)? ");
                int amount = input.nextInt();

                // Check whether the player's move is valid.
                if (game.isValidMove(amount)) {
                    game.takeStones(amount);

                    // Check whether the player removed the final stone.
                    if (game.isGameOver()) {
                        System.out.println("You took the last stone. You lose!");
                        break;
                    }

                    // Switch to the computer's turn.
                    playerTurn = false;

                } else {
                    // Ask the player to try again if the move is invalid.
                    System.out.println("Invalid move. Try again.");
                }

            } else {
                // Let the computer choose and make its move.
                int amount = game.computerMove();

                System.out.println("Computer takes " + amount + " stones.");

                // Check whether the computer removed the final stone.
                if (game.isGameOver()) {
                    System.out.println("Computer took the last stone. You win!");
                    break;
                }

                // Switch back to the player's turn.
                playerTurn = true;
            }
        }

        // Close the Scanner after the game ends.
        input.close();
    }
}

/*
SCREEN DUMP

Test Case 1:
Welcome to Nim2!

Starting stones: 20

Would you like to go first? (yes/no): yes

Stones remaining: 20

How many stones would you like to take (1-3)? 2

Stones remaining: 18
Computer takes 3 stones.

Test Case 2:
Welcome to Nim2!

Starting stones: 15

Would you like to go first? (yes/no): no

Stones remaining: 15
Computer takes 2 stones.

Stones remaining: 13

How many stones would you like to take (1-3)? 4
Invalid move. Try again.
*/