import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class PrintCurrentTime {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter time (hour minute second): ");
            int hour = scanner.nextInt();
            int minute = scanner.nextInt();
            int second = scanner.nextInt();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            System.out.println(LocalTime.of(hour, minute, second).format(formatter));
        }
    }
}
