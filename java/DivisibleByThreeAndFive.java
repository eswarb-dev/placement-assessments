import java.util.Scanner;

public class DivisibleByThreeAndFive {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int number = scanner.nextInt();
            System.out.println(number % 3 == 0 && number % 5 == 0 ? "Yes" : "No");
        }
    }
}
