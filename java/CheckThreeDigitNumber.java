import java.util.Scanner;

public class CheckThreeDigitNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            boolean isThreeDigit = (number >= 100 && number <= 999)
                    || (number <= -100 && number >= -999);
            if (isThreeDigit) {
                System.out.println("Three-digit number");
            } else {
                System.out.println("Not a three-digit number");
            }
        }
    }
}
