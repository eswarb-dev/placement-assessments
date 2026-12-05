import java.util.Scanner;

public class DigitCountCategory {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            long number = scanner.nextLong();
            if (number >= -9 && number <= 9) {
                System.out.println("Single-digit");
            } else if ((number >= -99 && number <= -10) || (number >= 10 && number <= 99)) {
                System.out.println("Two-digit");
            } else if ((number >= -999 && number <= -100) || (number >= 100 && number <= 999)) {
                System.out.println("Three-digit");
            } else {
                System.out.println("More than three digits");
            }
        }
    }
}
