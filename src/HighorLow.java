import java.util.Scanner;
import java.util.Random;
public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random generator = new Random();

        int secretNumber = generator.nextInt(10) + 1;
        int guess = 0;
        String trash;
        boolean done = false;

        do {
            System.out.print("Guess the number (1–10): ");
            if (in.hasNextInt()) {
                guess = in.nextInt();
                in.nextLine();
                if (guess >= 1 && guess <= 10) {
                    done = true;
                } else {
                    System.out.println("Guess must be between 1 and 10!");
                }
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }
        } while (!done);

        System.out.println("The secret number was: " + secretNumber);

        if (guess < secretNumber) {
            System.out.println("Your guess was too low!");
        } else if (guess > secretNumber) {
            System.out.println("Your guess was too high!");
        } else {
            System.out.println("Your guess is on the money! ");
        }
    }
}

