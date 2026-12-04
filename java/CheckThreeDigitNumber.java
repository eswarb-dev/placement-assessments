import java.util.Scanner;

public class CheckThreeDigitNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int number = scanner.nextInt();
            boolean isThreeDigit = (number >= 100 && number <= 999)
                    || (number <= -100 && number >= -999);
            System.out.println(isThreeDigit ? "Three-digit number" : "Not a three-digit number");
        }
    }
}
