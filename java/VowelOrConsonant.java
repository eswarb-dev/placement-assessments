import java.util.Scanner;

public class VowelOrConsonant {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char character = scanner.next().charAt(0);
            if (!Character.isLetter(character)) {
                System.out.println("Not an alphabet");
            } else if ("aeiou".indexOf(Character.toLowerCase(character)) >= 0) {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
        }
    }
}
