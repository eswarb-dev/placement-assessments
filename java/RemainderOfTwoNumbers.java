import java.util.Scanner;

public class RemainderOfTwoNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int dividend = scanner.nextInt();
            int divisor = scanner.nextInt();
            if (divisor == 0) {
                throw new IllegalArgumentException("Divisor must not be zero.");
            }
            System.out.println(dividend % divisor);
        }
    }
}
