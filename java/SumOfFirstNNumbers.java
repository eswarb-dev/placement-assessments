import java.math.BigInteger;
import java.util.Scanner;

public class SumOfFirstNNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            BigInteger sum = BigInteger.ZERO;
            for (long number = 1; number <= n; number++) {
                sum = sum.add(BigInteger.valueOf(number));
            }
            System.out.println(sum);
        }
    }
}
