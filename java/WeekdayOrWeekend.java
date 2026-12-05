import java.util.Scanner;

public class WeekdayOrWeekend {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int day = scanner.nextInt();
            switch (day) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    System.out.println("Weekday");
                    break;
                case 6:
                case 7:
                    System.out.println("Weekend");
                    break;
                default:
                    System.out.println("Invalid day number");
            }
        }
    }
}
