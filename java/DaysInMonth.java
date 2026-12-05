import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int year = scanner.nextInt();
            int month = scanner.nextInt();
            if (year <= 0 || month < 1 || month > 12) {
                System.out.println("Invalid year or month");
            } else {
                int days = switch (month) {
                    case 2 -> year % 400 == 0 || (year % 4 == 0 && year % 100 != 0) ? 29 : 28;
                    case 4, 6, 9, 11 -> 30;
                    default -> 31;
                };
                System.out.println(days);
            }
        }
    }
}
