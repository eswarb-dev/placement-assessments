import java.math.BigInteger;
import java.util.Scanner;

public class SumOfEvenNumbersUpToN {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            BigInteger sum = BigInteger.ZERO;
            for (long number = 2; number <= n; number += 2) {
                sum = sum.add(BigInteger.valueOf(number));
            }
            System.out.println(sum);
        }
    }
}
