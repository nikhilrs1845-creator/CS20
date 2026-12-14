package Mastery;

/*
 * Name: Nikhil Stephenson
 * Course: CSE 3120 Object-Orientated Programming 1
 * Assignment: Game of 21
 *
 * Description:
 * This class contains the methods used to play Game of 21.
 * It deals random cards, determines card values and names,
 * calculates totals, and determines the winner.
 */

public class GameOf21 {

    // Generates a random card between 1 and 13.
    public int dealCard() {
        return (int) (Math.random() * 13) + 1;
    }

    // Returns the value of a card. Face cards are worth 10.
    public int cardValue(int card) {
        if (card > 10) {
            return 10;
        }

        return card;
    }

    // Converts a card number into its corresponding name.
    public String cardName(int card) {
        if (card == 1) {
            return "Ace";
        } else if (card == 11) {
            return "Jack";
        } else if (card == 12) {
            return "Queen";
        } else if (card == 13) {
            return "King";
        } else {
            return "" + card;
        }
    }

    /*
     * Calculates the total value of up to three cards.
     * Aces are initially worth 1 and can be worth 11
     * if adding 10 does not cause the total to exceed 21.
     */
    public int calculateTotal(int card1, int card2, int card3) {

        // Calculate the initial total using the card values.
        int total = cardValue(card1) + cardValue(card2);

        // Include the third card if one was dealt.
        if (card3 != 0) {
            total += cardValue(card3);
        }

        // Count the number of aces in the hand.
        int aces = 0;

        if (card1 == 1) {
            aces++;
        }

        if (card2 == 1) {
            aces++;
        }

        if (card3 == 1) {
            aces++;
        }

        // Increase the value of each ace when possible.
        for (int i = 0; i < aces; i++) {
            if (total + 10 <= 21) {
                total += 10;
            }
        }

        return total;
    }

    /*
     * Compares the player's and computer's totals
     * and returns the result of the game.
     */
    public String determineWinner(int playerTotal, int computerTotal) {

        if (playerTotal > 21) {
            return "Computer wins!";
        } else if (computerTotal > 21) {
            return "Player wins!";
        } else if (playerTotal > computerTotal) {
            return "Player wins!";
        } else if (computerTotal > playerTotal) {
            return "Computer wins!";
        } else {
            return "It's a tie!";
        }
    }
}

/*
SCREEN DUMP

Test Case 1:
Cards: Ace, King, 5
Card values: 1, 10, 5
Calculated total: 16

Player total: 19
Computer total: 17
Result: Player wins!


Test Case 2:
Cards: Ace, 7, 9
Card values: 1, 7, 9
Calculated total: 17

Player total: 22
Computer total: 18
Result: Computer wins!
*/