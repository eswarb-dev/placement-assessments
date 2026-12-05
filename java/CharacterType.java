import java.util.Scanner;

public class CharacterType {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char character = scanner.next().charAt(0);
            if (Character.isUpperCase(character)) {
                System.out.println("Uppercase");
            } else if (Character.isLowerCase(character)) {
                System.out.println("Lowercase");
            } else if (Character.isDigit(character)) {
                System.out.println("Digit");
            } else {
                System.out.println("Special symbol");
            }
        }
    }
}
