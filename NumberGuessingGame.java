
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("       🎮 NUMBER GUESSING GAME");
        System.out.println("╚══════════════════════════════════╝");

        System.out.println("🌟 Welcome, Player!");
        System.out.println("🎯 I have selected a secret number.");
        System.out.println("🔢 Guess a number between 1 and 100!");
        System.out.println("💡 Let's see how smart you are!");
        System.out.println("------------------------------------");

        do {
            System.out.print("👉 Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < number) {
                System.out.println("📉 Too Low!");
                System.out.println("💪 Try again! You can do it!");
            }
            else if (guess > number) {
                System.out.println("📈 Too High!");
                System.out.println("🔥 Keep trying, Player!");
            }
            else {
                System.out.println("\n🎉 CONGRATULATIONS! 🎉");
                System.out.println("🏆 You guessed the correct number!");
                System.out.println("🎯 Total Attempts: " + attempts);
                System.out.println("🌈 Amazing performance!");
            }

            System.out.println("------------------------------------");

        } while (guess != number);

        System.out.println("💖 Thank you for playing!");
        System.out.println("👋 See you again!");
        System.out.println("====================================");

        sc.close();
    }
}
