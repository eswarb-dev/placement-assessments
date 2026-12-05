import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double fahrenheit = scanner.nextDouble();
            System.out.println((fahrenheit - 32) * 5 / 9);
        }
    }
}
