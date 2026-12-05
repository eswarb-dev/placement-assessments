import java.math.BigInteger;
import java.util.Scanner;

public class AdamNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            if (number < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            BigInteger original = BigInteger.valueOf(number);
            BigInteger reversed = reverseDigits(original);
            BigInteger square = original.multiply(original);
            BigInteger reversedSquare = reverseDigits(square);
            BigInteger squareOfReversed = reversed.multiply(reversed);

            System.out.println(squareOfReversed.equals(reversedSquare)
                    ? "Adam Number"
                    : "Not an Adam Number");
        }
    }

    private static BigInteger reverseDigits(BigInteger number) {
        BigInteger reversed = BigInteger.ZERO;
        BigInteger ten = BigInteger.TEN;
        while (number.compareTo(BigInteger.ZERO) > 0) {
            BigInteger lastDigit = number.remainder(ten);
            reversed = reversed.multiply(ten).add(lastDigit);
            number = number.divide(ten);
        }
        return reversed;
    }
}
