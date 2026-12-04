import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class PrintCurrentTime {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println(LocalTime.now().format(formatter));
    }
}
