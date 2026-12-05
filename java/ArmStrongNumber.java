import java.util.Scanner;

public class ArmStrongNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            if (number < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            int digitCount = String.valueOf(number).length();
            long remaining = number;
            long sum = 0;
            do {
                long digit = remaining % 10;
                long digitPower = 1;
                for (int exponent = 0; exponent < digitCount; exponent++) {
                    digitPower *= digit;
                }
                sum += digitPower;
                remaining /= 10;
            } while (remaining > 0);

            if (number == sum) {
                System.out.println("Armstrong Number");
            } else {
                System.out.println("Not Armstrong Number");
            }
        }
    }
}
