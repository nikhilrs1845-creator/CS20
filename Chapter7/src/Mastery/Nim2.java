package Mastery;

/*
 * Name: Nikhil Stephenson
 * Course: CSE 3120 Object-Orientated Programming 1
 * Assignment: Nim2
 *
 * Description:
 * This class manages the Nim2 game. It generates a random
 * starting number of stones, validates moves, allows stones
 * to be removed, and checks when the game is over.
 */

public class Nim2 {

    // Stores the number of stones remaining in the game.
    private int stones;

    /*
     * Constructor randomly generates the starting number
     * of stones between 15 and 30.
     */
    public Nim2() {
        stones = (int)(Math.random() * 16) + 15;
    }

    // Returns the current number of stones.
    public int getStones() {
        return stones;
    }

    /*
     * Checks whether a move is valid.
     * A player can remove between 1 and 3 stones,
     * but cannot remove more stones than remain.
     */
    public boolean isValidMove(int amount) {
        return amount >= 1 && amount <= 3 && amount <= stones;
    }

    // Removes the specified number of stones.
    public void takeStones(int amount) {
        stones -= amount;
    }

    /*
     * Randomly selects how many stones the computer removes.
     * The computer can remove between 1 and 3 stones,
     * depending on how many stones remain.
     */
    public int computerMove() {
        int amount = (int)(Math.random() * Math.min(3, stones)) + 1;
        stones -= amount;
        return amount;
    }

    // Returns true when no stones remain.
    public boolean isGameOver() {
        return stones == 0;
    }
}

/*
SCREEN DUMP

Test Case 1:
Starting stones: 20
Player takes 3 stones.
Stones remaining: 17
Computer takes 2 stones.
Stones remaining: 15

Test Case 2:
Starting stones: 15
Player takes 3 stones.
Stones remaining: 12
Computer takes 3 stones.
Stones remaining: 9
*/