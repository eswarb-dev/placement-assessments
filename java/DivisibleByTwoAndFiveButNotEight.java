import java.util.Scanner;

public class DivisibleByTwoAndFiveButNotEight {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            boolean matches = number % 2 == 0 && number % 5 == 0 && number % 8 != 0;
            if (matches) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}
