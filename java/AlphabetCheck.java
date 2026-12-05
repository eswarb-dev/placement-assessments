import java.util.Scanner;

public class AlphabetCheck {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char character = scanner.next().charAt(0);
            if (Character.isLetter(character)) {
                System.out.println("Alphabet");
            } else {
                System.out.println("Not an alphabet");
            }
        }
    }
}
