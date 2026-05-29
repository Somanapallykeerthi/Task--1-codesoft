import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        String playAgain;

        do {
            int randomNumber = rand.nextInt(100) + 1;

            int attempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\n=== NUMBER GAME ===");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + attempts + " attempts.");

            while (attempts > 0) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                // Check guess
                if (guess == randomNumber) {
                    System.out.println("Correct! You guessed the number.");
                    guessedCorrectly = true;
                    score++;
                    break;
                } else if (guess > randomNumber) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                attempts--;
                System.out.println("Attempts left: " + attempts);
            }

            // If user failed
            if (!guessedCorrectly) {
                System.out.println("You lost!");
                System.out.println("The correct number was: " + randomNumber);
            }

            // Display score
            System.out.println("Current Score: " + score);

            // Ask for another round
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}