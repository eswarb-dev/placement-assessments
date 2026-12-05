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
                int days;
                switch (month) {
                    case 2:
                        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                            days = 29;
                        } else {
                            days = 28;
                        }
                        break;
                    case 4:
                    case 6:
                    case 9:
                    case 11:
                        days = 30;
                        break;
                    default:
                        days = 31;
                }
                System.out.println(days);
            }
        }
    }
}
