import java.util.Scanner;

public class PrintMiddleDigitOfThreeDigitNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = Math.abs(scanner.nextInt());
            System.out.println((number / 10) % 10);
        }
    }
}
