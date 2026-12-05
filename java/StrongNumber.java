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

            int[] factorials = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
            int remaining = number;
            long factorialSum = 0;
            do {
                factorialSum += factorials[remaining % 10];
                remaining /= 10;
            } while (remaining > 0);

            System.out.println(factorialSum == number ? "Strong Number" : "Not a Strong Number");
        }
    }
}
