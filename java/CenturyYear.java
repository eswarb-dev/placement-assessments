import java.util.Scanner;

public class CenturyYear {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int year = scanner.nextInt();
            if (year > 0 && year % 100 == 0) {
                System.out.println("Century year");
            } else {
                System.out.println("Not a century year");
            }
        }
    }
}
