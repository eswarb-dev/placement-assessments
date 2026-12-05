import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int year = scanner.nextInt();
            if (year <= 0) {
                System.out.println("Invalid year");
            } else {
                boolean leap = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
                if (leap) {
                    System.out.println("Leap year");
                } else {
                    System.out.println("Not a leap year");
                }
            }
        }
    }
}
