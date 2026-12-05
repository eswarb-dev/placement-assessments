import java.util.Scanner;

public class PerimeterOfRectangle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double length = scanner.nextDouble();
            double width = scanner.nextDouble();
            System.out.println(2 * (length + width));
        }
    }
}
