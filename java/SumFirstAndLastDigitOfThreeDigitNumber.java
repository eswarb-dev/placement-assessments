import java.util.Scanner;

public class SumFirstAndLastDigitOfThreeDigitNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int number = Math.abs(scanner.nextInt());
            int firstDigit = number / 100;
            int lastDigit = number % 10;
            System.out.println(firstDigit + lastDigit);
        }
    }
}
