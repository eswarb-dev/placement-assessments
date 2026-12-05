import java.util.Scanner;

public class SeasonByMonth {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int month = scanner.nextInt();
            switch (month) {
                case 12, 1, 2 -> System.out.println("Winter");
                case 3, 4, 5 -> System.out.println("Spring");
                case 6, 7, 8 -> System.out.println("Summer");
                case 9, 10, 11 -> System.out.println("Autumn");
                default -> System.out.println("Invalid month number");
            }
        }
    }
}
