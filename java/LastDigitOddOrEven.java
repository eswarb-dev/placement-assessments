import java.util.Scanner;

public class LastDigitOddOrEven {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int number = scanner.nextInt();
            int lastDigit = Math.abs(number % 10);
            System.out.println(lastDigit % 2 == 0 ? "Even" : "Odd");
        }
    }
}
