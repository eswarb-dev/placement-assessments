import java.math.BigInteger;
import java.util.Scanner;

public class FactorialOfN {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            BigInteger factorial = BigInteger.ONE;
            for (long number = 2; number <= n; number++) {
                factorial = factorial.multiply(BigInteger.valueOf(number));
            }
            System.out.println(factorial);
        }
    }
}
