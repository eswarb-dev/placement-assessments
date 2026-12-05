import java.util.Scanner;

public class DigitCheck {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char character = scanner.next().charAt(0);
            if (Character.isDigit(character)) {
                System.out.println("Digit");
            } else {
                System.out.println("Not a digit");
            }
        }
    }
}
