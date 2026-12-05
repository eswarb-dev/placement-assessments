import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            if (number < 0) {
                System.out.println("Enter a non-negative number");
            } else {
                long square = (long) number * number;
                long digitSum = 0;
                while (square > 0) {
                    digitSum += square % 10;
                    square /= 10;
                }
                if (digitSum == number) {
                    System.out.println("Neon");
                } else {
                    System.out.println("Not neon");
                }
            }
        }
    }
}
