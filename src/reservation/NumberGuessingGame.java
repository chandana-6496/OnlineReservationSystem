package reservation;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stubs
		        Scanner scanner = new Scanner(System.in);
		        Random random = new Random();
		        String playAgain;

		        System.out.println(" Welcome to Number Guessing Game!");

		        do {
		            int maxRange = 100;
		            int maxAttempts = 5;

		            // Difficulty selection
		            System.out.println("\nChoose Difficulty Level:");
		            System.out.println("1. Easy (1-50)");
		            System.out.println("2. Medium (1-100)");
		            System.out.println("3. Hard (1-200)");
		            System.out.print("Enter choice: ");

		            int choice = scanner.nextInt();

		            if (choice == 1) {
		                maxRange = 50;
		            } else if (choice == 3) {
		                maxRange = 200;
		            }

		            int number = random.nextInt(maxRange) + 1;
		            int guess = 0;
		            int attempts = 0;

		            System.out.println("\nGuess a number between 1 and " + maxRange);

	   	            while (guess != number && attempts < maxAttempts) {
		                System.out.print("Enter your guess: ");
		                guess = scanner.nextInt();
		                attempts++;

		                if (guess > number) {
		                    System.out.println("Too high!");
		                } else if (guess < number) {
		                    System.out.println("Too low!");
		                } else {
		                    System.out.println("Correct! You guessed in " + attempts + " attempts.");
		                }
		            }

		            if (guess != number) {
		                System.out.println(" Game Over! The number was: " + number);
		            }

		            // Score system
		            int score = (maxAttempts - attempts + 1) * 10;
		            if (guess == number) {
		                System.out.println("⭐ Your Score: " + score);
		            }

		            // Play again option
		            System.out.print("\nDo you want to play again? (yes/no): ");
		            playAgain = scanner.next();

		        } while (playAgain.equalsIgnoreCase("yes"));

		        System.out.println("Thanks for playing!....");
		        scanner.close();
		    }
		}