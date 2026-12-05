import java.util.Scanner;

public class AutomorphicTwoDigitNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            if (number < 10 || number > 99) {
                System.out.println("Enter a two-digit positive number");
            } else {
                int square = number * number;
                if (square % 100 == number) {
                    System.out.println("Automorphic");
                } else {
                    System.out.println("Not automorphic");
                }
            }
        }
    }
}
