import java.util.Scanner;

public class SameLastDigitOfYears {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int firstYear = scanner.nextInt();
            int secondYear = scanner.nextInt();
            System.out.println(Math.abs(firstYear % 10) == Math.abs(secondYear % 10) ? "Yes" : "No");
        }
    }
}
