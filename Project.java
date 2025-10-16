import java.io.*;
import java.net.*;
import java.util.*;

public class Project {
    static String secret;
    static final String[] vault = {"prism", "quark", "bliss", "glyph", "quilt", "crisp", "joust", "plumb", "glyph", "brawn", "swift", "grove", "thorn", "flint", "grace", "bloom", "valor", "squad", "spire", "cease", "mirth"};
    static final char[][] keys = {{'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p'}, {' ', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', ' '}, {' ', ' ', 'z', 'x', 'c', 'v', 'b', 'n', 'm', ' ', ' '}};
    static String[][] board = new String[6][5];
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        input = new Scanner(System.in);
        secret = vault[new Random().nextInt(vault.length)];

        System.out.print("Press 'p' to begin playing or 't' to test: ");
        String choice = input.nextLine().toLowerCase();

        for (int i = 0; i < board.length; i++)
            Arrays.fill(board[i], " ");

        if ("p".equals(choice)) {
            playGame();
        } else if ("t".equals(choice)) {
            testMode();
        }
    }

    static void playGame() {
        int tries = 6;
        boolean win = false;
        while (tries > 0 && !win) {
            System.out.printf("%d tries left. Guess now!\n", tries);
            display();
            String guess = input.nextLine().toLowerCase();
            for (int i = 0; i < guess.length(); i++) {
                board[6 - tries][i] = validate(guess.charAt(i), i);
            }
            win = guess.equalsIgnoreCase(secret);
            if (win) break;
            tries--;
        }
        if(win){
            System.out.println("VICTORY");
        } else {
            System.out.println("LOST! It was " + secret);
        }
    }

    static void testMode() {
        boolean forever = true;
        while (forever) {
            System.out.print("Select 1 to sort, 2 to shuffle, 3 for custom word, or 4 to display: ");
            String selection = input.nextLine();
            switch (selection) {
                case "1":
                    Arrays.sort(vault);
                    System.out.println("Sorted.\n");
                    break;
                case "2":
                    shuffle();
                    System.out.println("Shuffled.\n");
                    break;
                case "3":
                    setupCustom();
                    break;
                case "4":
                    displayVault();
                    break;
            }
        }
    }

    static void shuffle() {
        Random rnd = new Random();
        for (int i = vault.length - 1; i > 0; i--) {
            int index = rnd.nextInt(i + 1);
            String temp = vault[index];
            vault[index] = vault[i];
            vault[i] = temp;
        }
    }

    static void setupCustom() {
        System.out.print("Set word (5 letters): ");
        String temp;
        while ((temp = input.nextLine()).length() != 5) {
            System.out.println("Must be 5 letters!");
        }
        secret = temp;
        playGame();
    }

    static void displayVault() {
        System.out.println(String.join(", ", vault));
    }

    static void display() {
        for (String[] row : board) {
            for (String cell : row) System.out.print(cell + " ");
            System.out.println();
        }
        for (char[] row : keys) {
            for (char key : row) System.out.print(key + " ");
            System.out.println();
        }
        System.out.println();
    }

    static String validate(char letter, int pos) {
        letter = Character.toLowerCase(letter);
        boolean found = secret.toLowerCase().indexOf(letter) >= 0;
        if (!found) {
            for (int i = 0; i < keys.length; i++) {
                for (int j = 0; j < keys[i].length; j++) {
                    if (keys[i][j] == letter) {
                        keys[i][j] = ' ';
                        break;
                    }
                }
            }
            return "\u0336" + letter;
        }
        if(secret.charAt(pos) == letter) return String.valueOf(Character.toUpperCase(letter));
        else return String.valueOf(letter);
    }
}