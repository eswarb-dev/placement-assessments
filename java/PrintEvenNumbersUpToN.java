import java.util.Scanner;

public class PrintEvenNumbersUpToN {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }
            for (long number = 2; number <= n; number += 2) {
                System.out.println(number);
            }
        }
    }
}
