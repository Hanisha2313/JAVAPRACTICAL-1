// Class: Dice
public class Dice {

    // Method to roll the dice
    public void rollDice() {
        // Math.random() returns a value between 0.0 and 1.0
        // Multiply by 6, then add 1 to get 1–6
        int diceNumber = (int)(Math.random() * 6) + 1;

        System.out.println("You rolled: " + diceNumber);
    }

    // Main method
    public static void main(String[] args) {
        Dice myDice = new Dice();     // Creating object
        myDice.rollDice();            // Calling the method
    }
}