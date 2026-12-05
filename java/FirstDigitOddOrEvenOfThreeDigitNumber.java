import java.util.Scanner;

public class FirstDigitOddOrEvenOfThreeDigitNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            int firstDigit = Math.abs(number / 100);
            System.out.println(firstDigit % 2 == 0 ? "Even" : "Odd");
        }
    }
}
