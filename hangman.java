import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class hangman {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    private static final int MAX_WRONG = 6;

    private static final String[] WORDS = {
        "JAVA", "COMPUTER", "KEYBOARD", "PROGRAMMER", "ALGORITHM",
        "MANGO", "GUAVA", "PHILIPPINES", "FRIEND", "SCHOOL"
    };

    private static final String[] STAGES = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    // 1. Main: Starts the program and asks the player to play again.
    public static void main(String[] args) {
        System.out.println("=== HANGMAN ===");
        boolean playAgain = true;

        while (playAgain) {
            playRound();
            playAgain = askPlayAgain();
        }

        System.out.println("Thank you for playing!");
    }

    // 2. playRound: Handles one complete round of the game.
    private static void playRound() {
        String word = pickWord();
        Set<Character> guessed = new TreeSet<>();
        int wrong = 0;

        while (wrong < MAX_WRONG && !isWordGuessed(word, guessed)) {
            drawHangman(wrong);
            printStatus(word, guessed, wrong);

            char letter = readLetter(guessed);
            guessed.add(letter);

            if (word.indexOf(letter) >= 0) {
                System.out.println("Correct!");
            } else {
                wrong++;
                System.out.println("Wrong!");
            }
        }

        drawHangman(wrong);

        if (isWordGuessed(word, guessed)) {
            System.out.println("\nYOU WIN! The word is " + word);
        } else {
            System.out.println("\nYOU LOSE! The word was " + word);
        }
    }

    // 3. pickWord: Selects a random word from the word list.
    private static String pickWord() {
        return WORDS[random.nextInt(WORDS.length)];
    }

    // 4. drawHangman: Displays the hangman drawing based on wrong guesses.
    private static void drawHangman(int wrong) {
        System.out.println("\n" + STAGES[wrong]);
    }

    // 5. printStatus: Displays the hidden word, wrong letters, and remaining chances.
    private static void printStatus(String word, Set<Character> guessed, int wrong) {
        StringBuilder display = new StringBuilder();

        for (char c : word.toCharArray()) {
            display.append(guessed.contains(c) ? c : '_').append(' ');
        }

        StringBuilder wrongLetters = new StringBuilder();

        for (char c : guessed) {
            if (word.indexOf(c) < 0) {
                wrongLetters.append(c).append(' ');
            }
        }

        System.out.println("\nWord: " + display);
        System.out.println("Wrong letters: " + wrongLetters);
        System.out.println("Remaining chances: " + (MAX_WRONG - wrong));
    }

    // 6. readLetter: Gets the player's guessed letter and checks if it is valid.
    private static char readLetter(Set<Character> guessed) {
        while (true) {
            System.out.print("Guess a letter: ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Please enter only one letter.");
            } else if (guessed.contains(input.charAt(0))) {
                System.out.println("You have already guessed that letter.");
            } else {
                return input.charAt(0);
            }
        }
    }

    // 7. isWordGuessed: Checks if all the letters of the word have been guessed.
    private static boolean isWordGuessed(String word, Set<Character> guessed) {
        for (char c : word.toCharArray()) {
            if (!guessed.contains(c)) {
                return false;
            }
        }

        return true;
    }

    // 8. askPlayAgain: Asks the player if they want to play another round.
    private static boolean askPlayAgain() {
        System.out.print("\nPlay again? (y/n): ");
        return scanner.nextLine().trim().toLowerCase().startsWith("y");
    }
}
