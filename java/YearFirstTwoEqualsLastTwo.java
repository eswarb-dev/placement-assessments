import java.util.Scanner;

public class YearFirstTwoEqualsLastTwo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int year = scanner.nextInt();
            if (year < 1000 || year > 9999) {
                System.out.println("Enter a four-digit year");
            } else {
                System.out.println(year / 100 == year % 100 ? "Equal" : "Not equal");
            }
        }
    }
}
