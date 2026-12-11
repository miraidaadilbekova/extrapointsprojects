public class Main {
    static final int MAX_WRONG = 6;
    static final int POINTS_PER_LETTER = 10;
    static String[] WORDS = {"JAVA", "COMPUTER", "KEYBOARD", "PROGRAM", "VARIABLE", "ARRAY"};

    static String buildDisplay(String word, boolean[] revealed) {
        String result = " ";
        for (int i = 0; i < word.length(); i += 1) {
            if (revealed[i]) {
                result = result + word.charAt(i);
            } else {
                result = result + "_";
            }
        }
        return result;
    }

    static boolean isValidInput(String input) {
        if (input.length() != 1) {
            return false;
        }
        char ch = input.charAt(0);
        return ch >= 'A' && ch <= 'Z';
    }


    static int revealLetter(String word, boolean[] revealed, char letter) {
        int count = 0;
        for (int i = 0; i < word.length(); i += 1) {
            if (word.charAt(i) == letter && !revealed[i]) {
                revealed[i] = true;
                count += 1;
            }
        }
        return count;
    }


    static boolean containsLetter(String word, char letter) {
        for (int i = 0; i < word.length(); i += 1) {
            if (word.charAt(i) == letter) {
                return true;
            }
        }
        return false;
    }

    static boolean allRevealed(boolean[] revealed) {
        for (int i = 0; i < revealed.length; i += 1) {
            if (!revealed[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        java.util.Random rng = new java.util.Random();
        String word = WORDS[rng.nextInt(WORDS.length)];
        boolean[] revealed = new boolean[word.length()];
        boolean[] guessed = new boolean[26];
        int score = 0;
        int attemptsLeft = MAX_WRONG;
        String wrongLetters = " ";
        System.out.println(" == = WHEEL OF FORTUNE ===");
        System.out.println("Guess the word one uppercase letter at a time.");
        System.out.println("You are allowed " + MAX_WRONG + "wrong guesses.");
        System.out.println();
        while (attemptsLeft > 0 && !allRevealed(revealed)) {
            System.out.println("Word: " + buildDisplay(word, revealed));
            System.out.println("Score: " + score + " |Attempts left: " + attemptsLeft);
            System.out.println("Wrong letters: " + wrongLetters);
            System.out.print("Guess: ");
            String input = sc.nextLine().trim();
            if (!isValidInput(input)) {
                System.out.println("Invalid input.Enter ONE uppercase letter A - Z.");
                System.out.println();
                continue;
            }
            char letter = input.charAt(0);
            int index = letter - 'A';
            if (guessed[index]) {
                System.out.println("You already guessed " + letter + ".Try another letter.");
                System.out.println();
                continue;
            }
            guessed[index] = true;
            if (containsLetter(word, letter)) {
                int newlyRevealed = revealLetter(word, revealed, letter);
                score += newlyRevealed * POINTS_PER_LETTER;
                System.out.println("Correct ! " + newlyRevealed + "letter(s) revealed, + "
                        + (newlyRevealed * POINTS_PER_LETTER) + "points.");
            } else {
                attemptsLeft -= 1;
                wrongLetters = wrongLetters + letter + " ";
                System.out.println("Wrong !Attempts left: " + attemptsLeft);
            }
            System.out.println();
        }
        System.out.println("Word: " + buildDisplay(word, revealed));
        if (allRevealed(revealed)) {
            System.out.println("You win !");
        } else {
            System.out.println("You lose !");
        }
        System.out.println("The word was: " + word);
        System.out.println("Final score: " + score);
        sc.close();
    }
}
