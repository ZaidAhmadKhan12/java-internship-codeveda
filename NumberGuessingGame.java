
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
   public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1; 
        int maxAttempts = 5;
        int guess;

        System.out.println("Number Guessing Game");
        System.out.println("Guess a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts.");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Attempt " + attempt + ": Enter your guess: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); 
                attempt--;
                continue;
            }

            guess = sc.nextInt();

            if (guess == secretNumber) {
                System.out.println("Congratulations! You guessed the correct number.");
                break;
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }

            if (attempt == maxAttempts) {
                System.out.println("Game Over! The correct number was: " + secretNumber);
            }
        }

        sc.close();
    }
}
