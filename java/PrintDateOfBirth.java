import java.time.LocalDate;
import java.util.Scanner;

public class PrintDateOfBirth {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your date of birth (day month year): ");
            int day = scanner.nextInt();
            int month = scanner.nextInt();
            int year = scanner.nextInt();
            LocalDate date = LocalDate.of(year, month, day);
            System.out.printf("%02d/%02d/%04d%n", date.getDayOfMonth(),
                    date.getMonthValue(), date.getYear());
        }
    }
}
