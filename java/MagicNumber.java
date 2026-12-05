import java.util.Scanner;

public class MagicNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            if (number < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }

            int reduced = number;
            while (reduced > 9) {
                int digitSum = 0;
                while (reduced > 0) {
                    digitSum += reduced % 10;
                    reduced /= 10;
                }
                reduced = digitSum;
            }

            if (reduced == 1) {
                System.out.println("Magic Number");
            } else {
                System.out.println("Not a Magic Number");
            }
        }
    }
}
