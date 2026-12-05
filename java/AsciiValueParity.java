import java.util.Scanner;

public class AsciiValueParity {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char character = scanner.next().charAt(0);
            int value = character;
            if (value % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }
        }
    }
}
