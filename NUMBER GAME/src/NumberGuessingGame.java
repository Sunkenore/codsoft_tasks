import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        char playAgain;

        System.out.println("===== NUMBER GUESSING GAME =====");

        do {
            // Generate random number between 1 and 100
            int number = random.nextInt(100) + 1;

            int maxAttempts = 7;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            // Guessing loop
            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You guessed the number!");
                    System.out.println("Number of attempts: " + attempts);

                    // Score based on number of attempts
                    int score = (maxAttempts - attempts + 1) * 10;
                    totalScore += score;

                    System.out.println("You scored: " + score + " points.");
                    guessedCorrectly = true;
                    break;

                } else if (guess < number) {
                    System.out.println("Too low! Try a higher number.");

                } else {
                    System.out.println("Too high! Try a lower number.");
                }

                System.out.println("Attempts remaining: "
                        + (maxAttempts - attempts));
            }

            // If user fails to guess
            if (!guessedCorrectly) {
                System.out.println("\nYou have used all your attempts.");
                System.out.println("The correct number was: " + number);
            }

            // Display total score
            System.out.println("Your total score: " + totalScore);

            // Ask for another round
            System.out.print("\nDo you want to play another round? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n===== GAME OVER =====");
        System.out.println("Final Score: " + totalScore);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}