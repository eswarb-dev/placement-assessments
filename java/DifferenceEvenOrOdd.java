import java.util.Scanner;

public class DifferenceEvenOrOdd {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            System.out.println((first & 1) == (second & 1) ? "Even" : "Odd");
        }
    }
}
