import java.util.Scanner;

public class RemainderOfTwoNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int dividend = scanner.nextInt();
            int divisor = scanner.nextInt();
            if (divisor == 0) {
                throw new IllegalArgumentException("Divisor must not be zero.");
            }
            System.out.println(dividend % divisor);
        }
    }
}
