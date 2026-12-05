import java.util.Scanner;

public class PointQuadrant {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double x = scanner.nextDouble();
            double y = scanner.nextDouble();
            if (x == 0 && y == 0) {
                System.out.println("Origin");
            } else if (x == 0) {
                System.out.println("Y-axis");
            } else if (y == 0) {
                System.out.println("X-axis");
            } else if (x > 0 && y > 0) {
                System.out.println("Quadrant I");
            } else if (x < 0 && y > 0) {
                System.out.println("Quadrant II");
            } else if (x < 0) {
                System.out.println("Quadrant III");
            } else {
                System.out.println("Quadrant IV");
            }
        }
    }
}
