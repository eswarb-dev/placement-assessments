import java.util.Scanner;

public class DistanceBetweenTwoPoints {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double x1 = scanner.nextDouble();
            double y1 = scanner.nextDouble();
            double x2 = scanner.nextDouble();
            double y2 = scanner.nextDouble();
            System.out.println(Math.hypot(x2 - x1, y2 - y1));
        }
    }
}
