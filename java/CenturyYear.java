import java.util.Scanner;

public class CenturyYear {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int year = scanner.nextInt();
            System.out.println(year > 0 && year % 100 == 0 ? "Century year" : "Not a century year");
        }
    }
}
