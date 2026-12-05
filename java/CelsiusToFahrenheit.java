import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double celsius = scanner.nextDouble();
            System.out.println(celsius * 9 / 5 + 32);
        }
    }
}
