import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double first = scanner.nextDouble();
            double second = scanner.nextDouble();
            double third = scanner.nextDouble();
            if (first <= 0 || second <= 0 || third <= 0
                    || first + second <= third || first + third <= second || second + third <= first) {
                System.out.println("Invalid triangle");
            } else if (first == second && second == third) {
                System.out.println("Equilateral");
            } else if (first == second || first == third || second == third) {
                System.out.println("Isosceles");
            } else {
                System.out.println("Scalene");
            }
        }
    }
}
