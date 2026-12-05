import java.util.Scanner;

public class AlphabetCheck {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char character = scanner.next().charAt(0);
            System.out.println(Character.isLetter(character) ? "Alphabet" : "Not an alphabet");
        }
    }
}
