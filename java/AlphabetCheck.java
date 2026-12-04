import java.util.Scanner;

public class AlphabetCheck {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            char character = scanner.next().charAt(0);
            System.out.println(Character.isLetter(character) ? "Alphabet" : "Not an alphabet");
        }
    }
}
