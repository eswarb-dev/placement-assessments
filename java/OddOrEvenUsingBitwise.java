import java.util.Scanner;

public class OddOrEvenUsingBitwise {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            System.out.println((number & 1) == 0 ? "Even" : "Odd");
        }
    }
}
