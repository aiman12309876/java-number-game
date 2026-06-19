import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int min = 1;
        int max = 100;
        int target = random.nextInt(max - min + 1) + min;
        int guess = 0;
        int attempts = 0;
        int maxAttempts = 10;
        boolean guessed = false;

        System.out.println("============================================");
        System.out.println("         WELCOME TO THE NUMBER GAME        ");
        System.out.println("============================================");
        System.out.println("Guess a number between " + min + " and " + max);
        System.out.println("You have " + maxAttempts + " attempts.");
        System.out.println("============================================");

        while (attempts < maxAttempts && !guessed) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess == target) {
                System.out.println(" Correct! You guessed the number in " + attempts + " attempts.");
                guessed = true;
            } else if (guess < target) {
                System.out.println(" Too low! Try again.");
            } else {
                System.out.println(" Too high! Try again.");
            }

            int remaining = maxAttempts - attempts;
            if (!guessed && remaining > 0) {
                System.out.println("Attempts remaining: " + remaining);
            }
        }

        if (!guessed) {
            System.out.println("\n Out of attempts! The number was: " + target);
        }

        System.out.println("============================================");
        System.out.println("            GAME OVER                      ");
        System.out.println("============================================");

        scanner.close();
    }
}