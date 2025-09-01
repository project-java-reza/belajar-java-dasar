import java.util.Scanner;

public class HighLowGuessWhile {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int secret, guess;

        secret = 1 + (int) (Math.random() * 100);

        System.out.println("I am thinking of number from 1 to 100.");
        System.out.println("Try to guess it.");
        System.out.print("> ");
        guess = keyboard.nextInt();

        while (secret != guess) {
            if (guess < secret) {
                System.out.println("Sorry, your guess is too low.");
                System.out.print("Try again.\n> ");
                guess = keyboard.nextInt();
            }
            if (guess > secret) {
                System.out.println("Sorry, your guess is too high.");
                System.out.print("Try again.\n> ");
                guess = keyboard.nextInt();
            }
        }
        System.out.println("You guessed it! What are the oods?!?");
    }
}
