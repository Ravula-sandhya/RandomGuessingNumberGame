import java.util.Random;
import java.util.Scanner; // Import the Scanner class for user input

class RandomNumberGuessGame 
{
    public static void main(String[] args)
    {
        // 1. Setup Random Number Generator and Scanner
        Random random = new Random();
        
        // Generate a random number between 1 and 100 (inclusive)
        // nextInt(100) gives 0-99. Adding 1 makes it 1-100.
        int secretNumber = random.nextInt(100) + 1; 
        
        Scanner scanner = new Scanner(System.in);
        
        int userGuess = 0;
        int attempts = 0;
        final int MAX_ATTEMPTS = 10; // Set a maximum limit for the user

        System.out.println("----------------------------------------");
        System.out.println("Welcome to the Random Number Guessing Game!");
        System.out.println("I have picked a number between 1 and 100.");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");
        System.out.println("----------------------------------------");

        // 2. Game Loop
        // The loop continues until the user runs out of attempts
        while (attempts < MAX_ATTEMPTS) {
            System.out.print("\nEnter your guess: ");
            
            // Check if the user entered an integer
            if (scanner.hasNextInt()) {
                userGuess = scanner.nextInt();
                attempts++; // Increment attempt counter after a valid guess

                // 3. Comparison Logic
                if (userGuess == secretNumber) {
                    System.out.println("\n🎉 CONGRATULATIONS! 🎉");
                    System.out.println("You guessed the number " + secretNumber + " correctly!");
                    System.out.println("It took you " + attempts + " attempts.");
                    break; // Exit the loop because the game is won
                } else if (userGuess < secretNumber) {
                    System.out.println("Your guess (" + userGuess + ") is too LOW.");
                } else { // userGuess > secretNumber
                    System.out.println("Your guess (" + userGuess + ") is too HIGH.");
                }
                
                System.out.println("Attempts remaining: " + (MAX_ATTEMPTS - attempts));

            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // Consume the invalid input to avoid an infinite loop
            }
        }
        
        // 4. Game Over Condition
        if (attempts >= MAX_ATTEMPTS && userGuess != secretNumber) {
            System.out.println("\n----------------------------------------");
            System.out.println("GAME OVER! You ran out of attempts.");
            System.out.println("The secret number was: " + secretNumber);
            System.out.println("----------------------------------------");
        }
        
        scanner.close(); // Close the scanner to release resources
    }
}