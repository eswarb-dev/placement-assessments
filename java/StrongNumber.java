import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            if (number < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            int remaining = number;
            long factorialSum = 0;
            do {
                int digit = remaining % 10;
                int factorial = 1;
                for (int value = 1; value <= digit; value++) {
                    factorial *= value;
                }
                factorialSum += factorial;
                remaining /= 10;
            } while (remaining > 0);

            if (factorialSum == number) {
                System.out.println("Strong Number");
            } else {
                System.out.println("Not a Strong Number");
            }
        }
    }
}
