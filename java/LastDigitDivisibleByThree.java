import java.util.Scanner;

public class LastDigitDivisibleByThree {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            int lastDigit = Math.abs(number % 10);
            System.out.println(lastDigit % 3 == 0 ? "Yes" : "No");
        }
    }
}
