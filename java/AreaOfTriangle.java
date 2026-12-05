import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double base = scanner.nextDouble();
            double height = scanner.nextDouble();
            System.out.println(0.5 * base * height);
        }
    }
}
