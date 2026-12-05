import java.util.Scanner;

public class WeekdayOrWeekend {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int day = scanner.nextInt();
            switch (day) {
                case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
                case 6, 7 -> System.out.println("Weekend");
                default -> System.out.println("Invalid day number");
            }
        }
    }
}
